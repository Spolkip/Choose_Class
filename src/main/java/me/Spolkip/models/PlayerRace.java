package me.Spolkip.models;

import org.bukkit.Material;

public enum PlayerRace {
    GOBLIN("goblin", "Goblin", Material.GREEN_GLAZED_TERRACOTTA),
    DWARF("dwarf", "Dwarf", Material.COAL_ORE),
    VAMPIRE("vampire", "Vampire", Material.REDSTONE),
    ELF("elf", "Elf", Material.JUNGLE_LEAVES);

    private final String id;
    private final String displayName;
    private final Material icon;

    PlayerRace(String id, String displayName, Material icon) {
        this.id = id;
        this.displayName = displayName;
        this.icon = icon;
    }

    public String id() {
        return id;
    }

    public String displayName() {
        return displayName;
    }

    public Material icon() {
        return icon;
    }

    public int menuSlot() {
        return 9 + ordinal();
    }

    public static PlayerRace atMenuSlot(int slot) {
        PlayerRace[] choices = values();
        int index = slot - 9;
        return index >= 0 && index < choices.length ? choices[index] : null;
    }
}
