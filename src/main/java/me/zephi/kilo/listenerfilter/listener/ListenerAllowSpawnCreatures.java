package me.zephi.kilo.listenerfilter.listener;

import org.bukkit.entity.Animals;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;

public class ListenerAllowSpawnCreatures implements Listener {
    @EventHandler
    public void onCreatureSpawn(CreatureSpawnEvent e) {
        LivingEntity entity = e.getEntity();

        if (!(entity instanceof Monster) || !(entity instanceof Animals))
            return;

        e.setCancelled(true);
    }
}
