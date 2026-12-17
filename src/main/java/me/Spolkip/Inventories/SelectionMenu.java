package me.Spolkip.Inventories;

import me.Spolkip.Items.Items;
import me.Spolkip.models.PlayerClass;
import me.Spolkip.models.PlayerRace;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

public final class SelectionMenu implements InventoryHolder {
    public enum Kind { CLASS, RACE, PREVIEW }

    public static final int BACK_SLOT = 18;
    public static final int EXIT_SLOT = 22;
    public static final int NEXT_SLOT = 26;

    private final Kind kind;
    private final PlayerClass preview;
    private final Inventory inventory;

    private SelectionMenu(Kind kind, PlayerClass preview, String title) {
        this.kind = kind;
        this.preview = preview;
        inventory = Bukkit.createInventory(this, 27, Component.text(title));
    }

    public static SelectionMenu classMenu() {
        SelectionMenu menu = new SelectionMenu(Kind.CLASS, null, "Choose your class");
        Items items = new Items();
        for (int slot = 0; slot < menu.inventory.getSize(); slot++) {
            menu.inventory.setItem(slot, items.EmptyBlock());
        }
        menu.inventory.setItem(10, items.Warrior());
        menu.inventory.setItem(12, items.Archer());
        menu.inventory.setItem(14, items.Rogue());
        menu.inventory.setItem(16, items.Magician());
        menu.inventory.setItem(EXIT_SLOT, items.Close());
        return menu;
    }

    public static SelectionMenu raceMenu() {
        SelectionMenu menu = new SelectionMenu(Kind.RACE, null, "Choose your race");
        for (PlayerRace race : PlayerRace.values()) {
            ItemStack icon = new ItemStack(race.icon());
            icon.editMeta(meta -> meta.displayName(Component.text(race.displayName())));
            menu.inventory.setItem(race.menuSlot(), icon);
        }
        menu.inventory.setItem(EXIT_SLOT, new Items().Close());
        return menu;
    }

    public static SelectionMenu preview(PlayerClass playerClass) {
        SelectionMenu menu = new SelectionMenu(Kind.PREVIEW, playerClass, playerClass.displayName() + "'s inventory");
        ItemStack[][] contents = switch (playerClass) {
            case WARRIOR -> PreviewInventories.WarriorItems();
            case ARCHER -> PreviewInventories.ArcherItems();
            case ROGUE -> PreviewInventories.RogueItems();
            case WIZARD -> PreviewInventories.WizardItems();
        };
        menu.inventory.setContents(contents[0]);
        return menu;
    }

    public Kind kind() {
        return kind;
    }

    public PlayerClass previewClass() {
        return preview;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }
}
