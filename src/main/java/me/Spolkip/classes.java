package me.Spolkip;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import me.Spolkip.Commands.ReloadCommand;
import me.Spolkip.Commands.SelectionCommand;
import me.Spolkip.Custom_Items.CustomItemHandler;
import me.Spolkip.Custom_Items.FireOfInvisibility;
import me.Spolkip.Custom_Items.Magic_wand;
import me.Spolkip.Custom_Items.Mutipleshot_bow;
import me.Spolkip.Custom_Items.Stun_Sword;
import me.Spolkip.Custom_Items.custom_items;
import me.Spolkip.events.GUIClickEvent;
import me.Spolkip.events.JoinListener;
import me.Spolkip.services.ClassItemManager;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;

public final class classes extends JavaPlugin {
    public static NamespacedKey rpgItemKey;
    public static Map<String, custom_items> custom_items_map;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        rpgItemKey = new NamespacedKey(this, "rpgItem");
        custom_items_map = new HashMap<>();
        for (custom_items item : new custom_items[] {
                new FireOfInvisibility(), new Stun_Sword(), new Mutipleshot_bow(), new Magic_wand()
        }) {
            custom_items_map.put(item.getId(), item);
        }

        registerCommand("class", new SelectionCommand(this, SelectionCommand.MenuType.CLASS));
        registerCommand("race", new SelectionCommand(this, SelectionCommand.MenuType.RACE));
        registerCommand("choosereload", new ReloadCommand(this));
        var events = getServer().getPluginManager();
        events.registerEvents(new GUIClickEvent(this, new ClassItemManager(this)), this);
        events.registerEvents(new JoinListener(), this);
        events.registerEvents(new CustomItemHandler(), this);
    }

    private void registerCommand(String command, CommandExecutor executor) {
        Objects.requireNonNull(getCommand(command), "Missing command in plugin.yml: " + command)
                .setExecutor(executor);
    }
}
