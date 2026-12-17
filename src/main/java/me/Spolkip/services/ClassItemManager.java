package me.Spolkip.services;

import me.Spolkip.classes;
import me.Spolkip.models.PlayerClass;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

public final class ClassItemManager {
    private static final NamespacedKey CLASS_KEY = new NamespacedKey("discover", "class");
    private final NamespacedKey ownerKey;

    public ClassItemManager(JavaPlugin plugin) {
        ownerKey = new NamespacedKey(plugin, "loadout_owner");
    }

    public boolean select(Player player, PlayerClass choice) {
        PlayerInventory inventory = player.getInventory();
        ItemStack[] contents = inventory.getContents();
        String owner = player.getUniqueId().toString();
        var plan = LoadoutSlots.plan(
                inventory.getStorageContents().length, contents.length,
                slot -> isEmpty(contents[slot]),
                slot -> isIssuedTo(contents[slot], owner)
        );
        if (plan.isEmpty()) {
            return false;
        }

        ItemStack replacement = classes.custom_items_map.get(choice.itemId()).getItem();
        replacement.editMeta(meta -> meta.getPersistentDataContainer().set(ownerKey, PersistentDataType.STRING, owner));
        LoadoutSlots slots = plan.get();
        for (int slot : slots.issued()) {
            if (slot != slots.replacement()) {
                inventory.setItem(slot, null);
            }
        }
        inventory.setItem(slots.replacement(), replacement);
        player.getPersistentDataContainer().set(CLASS_KEY, PersistentDataType.STRING, choice.id());
        return true;
    }

    private static boolean isEmpty(ItemStack item) {
        return item == null || item.getType().isAir();
    }

    private boolean isIssuedTo(ItemStack item, String owner) {
        if (isEmpty(item)) {
            return false;
        }
        ItemMeta meta = item.getItemMeta();
        return meta != null && owner.equals(meta.getPersistentDataContainer().get(ownerKey, PersistentDataType.STRING));
    }
}
