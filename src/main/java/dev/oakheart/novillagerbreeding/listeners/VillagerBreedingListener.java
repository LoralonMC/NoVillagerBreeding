package dev.oakheart.novillagerbreeding.listeners;

import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityBreedEvent;
import org.bukkit.event.entity.EntityEnterLoveModeEvent;

public class VillagerBreedingListener implements Listener {

    // Cancel any villager breeding event
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onVillagerBreed(EntityBreedEvent event) {
        if (event.getEntityType() == EntityType.VILLAGER) {
            event.setCancelled(true);
        }
    }

    // Cancel villager spawning if it's due to breeding
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onVillagerSpawn(CreatureSpawnEvent event) {
        if (event.getEntityType() == EntityType.VILLAGER && event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.BREEDING) {
            event.setCancelled(true);
        }
    }

    // Prevent villagers from entering love mode (attempting to breed)
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onVillagerEnterLoveMode(EntityEnterLoveModeEvent event) {
        if (event.getEntityType() == EntityType.VILLAGER) {
            event.setCancelled(true);
        }
    }
}
