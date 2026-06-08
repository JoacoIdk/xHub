package me.zephi.kilo.listenerfilter.listener;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class ListenerAllowPlayerDamage implements Listener {
    @EventHandler
    public void onPlayerDamage(EntityDamageEvent e) {
        Entity entity = e.getEntity();

        if (!(entity instanceof Player))
            return;

        e.setDamage(0);
        e.setCancelled(true);
    }
}
