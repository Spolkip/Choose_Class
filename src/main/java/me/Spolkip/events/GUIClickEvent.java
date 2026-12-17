package me.Spolkip.events;

import me.Spolkip.Inventories.SelectionMenu;
import me.Spolkip.models.PlayerClass;
import me.Spolkip.models.PlayerRace;
import me.Spolkip.services.ClassItemManager;
import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

public final class GUIClickEvent implements Listener {
    private static final NamespacedKey RACE_KEY = new NamespacedKey("discover", "race");
    private final JavaPlugin plugin;
    private final ClassItemManager classItems;

    public GUIClickEvent(JavaPlugin plugin, ClassItemManager classItems) {
        this.plugin = plugin;
        this.classItems = classItems;
    }

    @EventHandler(ignoreCancelled = true)
    public void onClick(InventoryClickEvent event) {
        if (!(event.getView().getTopInventory().getHolder() instanceof SelectionMenu menu)) {
            return;
        }

        event.setCancelled(true);
        ItemStack item = event.getCurrentItem();
        int slot = event.getRawSlot();
        ClickType click = event.getClick();
        if (!(event.getWhoClicked() instanceof Player player)
                || slot < 0 || slot >= menu.getInventory().getSize()
                || item == null || item.getType().isAir()
                || (click != ClickType.LEFT && click != ClickType.RIGHT)) {
            return;
        }

        plugin.getServer().getScheduler().runTask(plugin, () -> {
            if (player.isOnline() && player.getOpenInventory().getTopInventory().getHolder() == menu) {
                handleClick(player, menu, slot, click);
            }
        });
    }

    @EventHandler(ignoreCancelled = true)
    public void onDrag(InventoryDragEvent event) {
        if (event.getView().getTopInventory().getHolder() instanceof SelectionMenu) {
            event.setCancelled(true);
        }
    }

    private void handleClick(Player player, SelectionMenu menu, int slot, ClickType click) {
        if (slot == SelectionMenu.EXIT_SLOT && click == ClickType.LEFT) {
            if (menu.kind() == SelectionMenu.Kind.PREVIEW) {
                player.openInventory(SelectionMenu.classMenu().getInventory());
            } else {
                player.closeInventory();
            }
            return;
        }

        switch (menu.kind()) {
            case CLASS -> {
                PlayerClass choice = PlayerClass.atMenuSlot(slot);
                if (choice == null) {
                    return;
                }
                if (click == ClickType.RIGHT) {
                    player.openInventory(SelectionMenu.preview(choice).getInventory());
                } else if (classItems.select(player, choice)) {
                    player.closeInventory();
                    player.sendMessage(Component.text("Class selected: " + choice.displayName()));
                } else {
                    player.sendMessage(Component.text("Free a storage slot before choosing a class."));
                }
            }
            case RACE -> {
                PlayerRace choice = PlayerRace.atMenuSlot(slot);
                if (choice != null && click == ClickType.LEFT) {
                    player.getPersistentDataContainer().set(RACE_KEY, PersistentDataType.STRING, choice.id());
                    player.closeInventory();
                    player.sendMessage(Component.text("Race selected: " + choice.displayName()));
                }
            }
            case PREVIEW -> {
                if (click == ClickType.LEFT && (slot == SelectionMenu.BACK_SLOT || slot == SelectionMenu.NEXT_SLOT)) {
                    int offset = slot == SelectionMenu.BACK_SLOT ? -1 : 1;
                    player.openInventory(SelectionMenu.preview(menu.previewClass().adjacent(offset)).getInventory());
                }
            }
        }
    }
}
