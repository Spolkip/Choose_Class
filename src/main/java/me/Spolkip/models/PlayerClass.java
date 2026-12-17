package me.Spolkip.models;

public enum PlayerClass {
    WARRIOR("war", "Warrior", "Stun_Sword"),
    ARCHER("arch", "Archer", "Mutipleshot_bow"),
    ROGUE("rogue", "Rogue", "FireOfInvisibility"),
    WIZARD("mage", "Wizard", "Magic_wand");

    private final String id;
    private final String displayName;
    private final String itemId;

    PlayerClass(String id, String displayName, String itemId) {
        this.id = id;
        this.displayName = displayName;
        this.itemId = itemId;
    }

    public String id() {
        return id;
    }

    public String displayName() {
        return displayName;
    }

    public String itemId() {
        return itemId;
    }

    public PlayerClass adjacent(int offset) {
        PlayerClass[] choices = values();
        return choices[Math.floorMod(ordinal() + offset, choices.length)];
    }

    public static PlayerClass atMenuSlot(int slot) {
        return switch (slot) {
            case 10 -> WARRIOR;
            case 12 -> ARCHER;
            case 14 -> ROGUE;
            case 16 -> WIZARD;
            default -> null;
        };
    }
}
