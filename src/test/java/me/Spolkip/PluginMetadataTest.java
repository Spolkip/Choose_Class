package me.Spolkip;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.InputStream;
import java.util.List;
import java.util.Set;
import me.Spolkip.models.PlayerClass;
import me.Spolkip.models.PlayerRace;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.plugin.PluginDescriptionFile;
import org.junit.jupiter.api.Test;

class PluginMetadataTest {
    @Test
    void packagedDescriptorRegistersCommandsAndProtectsReload() throws Exception {
        try (InputStream descriptor = getClass().getResourceAsStream("/plugin.yml")) {
            assertNotNull(descriptor);
            var plugin = new PluginDescriptionFile(descriptor);
            assertEquals("me.Spolkip.classes", plugin.getMain());
            assertFalse(plugin.getVersion().contains("${"));
            assertEquals(Set.of("class", "race", "choosereload"), plugin.getCommands().keySet());
            assertEquals(List.of("choose"), plugin.getCommands().get("class").get("aliases"));
            assertEquals("chooseclass.reload", plugin.getCommands().get("choosereload").get("permission"));
            assertEquals(PermissionDefault.OP, plugin.getPermissions().getFirst().getDefault());
        }
    }

    @Test
    void raceSlotsRoundTripAndClassPreviewsWrap() {
        for (PlayerRace race : PlayerRace.values()) {
            assertEquals(race, PlayerRace.atMenuSlot(race.menuSlot()));
        }
        assertEquals(PlayerClass.WIZARD, PlayerClass.WARRIOR.adjacent(-1));
        assertEquals(PlayerClass.WARRIOR, PlayerClass.WIZARD.adjacent(1));
    }
}
