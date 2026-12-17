package me.Spolkip.Commands;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import me.Spolkip.Inventories.SelectionMenu;
import net.kyori.adventure.text.Component;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class SelectionCommand implements CommandExecutor {
    public enum MenuType {
        CLASS("class"), RACE("race");

        private final String label;

        MenuType(String label) {
            this.label = label;
        }
    }

    private final JavaPlugin plugin;
    private final MenuType menu;
    private final Map<UUID, Long> lastOpened = new HashMap<>();

    public SelectionCommand(JavaPlugin plugin, MenuType menu) {
        this.plugin = plugin;
        this.menu = menu;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can open the " + menu.label + " menu.");
            return true;
        }

        int seconds = Math.max(0, plugin.getConfig().getInt("cooldowns." + menu.label + "-seconds", 10));
        long delay = TimeUnit.SECONDS.toNanos(seconds);
        long now = System.nanoTime();
        lastOpened.values().removeIf(previous -> now - previous >= delay);
        Long previous = lastOpened.get(player.getUniqueId());
        if (!player.isOp() && previous != null) {
            long remainingSeconds = TimeUnit.NANOSECONDS.toSeconds(delay - (now - previous) - 1) + 1;
            player.sendMessage(Component.text("You can reopen the " + menu.label + " menu in "
                    + remainingSeconds + " seconds."));
            return true;
        }

        SelectionMenu selection = menu == MenuType.CLASS ? SelectionMenu.classMenu() : SelectionMenu.raceMenu();
        player.openInventory(selection.getInventory());
        lastOpened.put(player.getUniqueId(), now);
        return true;
    }
}
