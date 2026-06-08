package me.zephi.kilo.build;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class BuildListener implements Listener {
    private final BuildHandler buildHandler;

    public BuildListener(BuildHandler buildHandler) {
        this.buildHandler = buildHandler;
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent e) {
        Player player = e.getPlayer();

        if (buildHandler.isEnabled(player))
            return;

        e.setBuild(false);
        e.setCancelled(true);
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent e) {
        Player player = e.getPlayer();

        if (buildHandler.isEnabled(player))
            return;

        e.setDropItems(false);
        e.setCancelled(true);
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent e) {
        Player player = e.getPlayer();

        if (!e.getAction().name().toLowerCase().contains("block"))
            return;

        if (buildHandler.isEnabled(player))
            return;

        e.setUseInteractedBlock(Event.Result.DENY);
        e.setUseItemInHand(Event.Result.DENY);
        e.setCancelled(true);
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();

        if (!buildHandler.isEnabled(player))
            return;

        buildHandler.togglePlayer(player);
    }
}
