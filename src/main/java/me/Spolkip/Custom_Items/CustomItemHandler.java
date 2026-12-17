package me.Spolkip.Custom_Items;

import me.Spolkip.classes;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.hanging.HangingBreakEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public final class CustomItemHandler implements Listener {
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerInteract(PlayerInteractEvent event) {
        Action action = event.getAction();
        boolean airClick = action == Action.LEFT_CLICK_AIR || action == Action.RIGHT_CLICK_AIR;
        if (event.getHand() != EquipmentSlot.HAND || (event.isCancelled() && !airClick)) {
            return;
        }

        ItemStack item = event.getItem();
        ItemMeta meta = item == null ? null : item.getItemMeta();
        if (meta == null) {
            return;
        }
        String id = meta.getPersistentDataContainer().get(classes.rpgItemKey, PersistentDataType.STRING);
        custom_items customItem = classes.custom_items_map.get(id);
        if (customItem == null) {
            return;
        }

        switch (action) {
            case RIGHT_CLICK_BLOCK, RIGHT_CLICK_AIR -> customItem.handleRightClick(event.getPlayer(), item, event);
            case LEFT_CLICK_BLOCK, LEFT_CLICK_AIR -> customItem.handleLeftClick(event.getPlayer(), item, event);
            default -> { }
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onHangingBreak(HangingBreakEvent event) {
        if (event.getCause() == HangingBreakEvent.RemoveCause.EXPLOSION) {
            event.setCancelled(true);
        }
    }
}
