package dev.oakheart.novillagerbreeding;

import dev.oakheart.novillagerbreeding.listeners.VillagerBreedingListener;
import org.bstats.bukkit.Metrics;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Level;

public final class NoVillagerBreeding extends JavaPlugin {

    @Override
    public void onEnable() {
        try {
            registerListeners();
            initializeMetrics();
            getLogger().info("NoVillagerBreeding plugin enabled!");
        } catch (Exception e) {
            getLogger().log(Level.SEVERE, "Failed to enable NoVillagerBreeding", e);
            getServer().getPluginManager().disablePlugin(this);
        }
    }

    @Override
    public void onDisable() {
        getLogger().info("NoVillagerBreeding plugin disabled!");
    }

    private void registerListeners() {
        getServer().getPluginManager().registerEvents(new VillagerBreedingListener(), this);
    }

    private void initializeMetrics() {
        int pluginId = 29482;
        new Metrics(this, pluginId);
    }
}
