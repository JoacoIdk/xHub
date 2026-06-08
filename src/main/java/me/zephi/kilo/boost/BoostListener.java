package me.zephi.kilo.boost;

import com.cryptomorin.xseries.XSound;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.util.Vector;

public class BoostListener implements Listener {
    private final BoostHandler boostHandler;
    private final double multiplier;
    private final double impulseY;
    private final boolean permissionRequired;

    public BoostListener(BoostHandler boostHandler, double multiplier, double impulseY, boolean permissionRequired) {
        this.boostHandler = boostHandler;
        this.multiplier = multiplier;
        this.impulseY = impulseY;
        this.permissionRequired = permissionRequired;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();

        if (!permissionRequired || player.hasPermission("kilo.action.boost"))
            player.setAllowFlight(true);
    }

    @EventHandler
    public void onPlayerGameModeChange(PlayerGameModeChangeEvent e) {
        Player player = e.getPlayer();

        player.setAllowFlight(true);
    }

    @EventHandler
    public void onPlayerToggleFly(PlayerToggleFlightEvent e) {
        Player player = e.getPlayer();

        if (boostHandler.isIgnored(player))
            return;

        e.setCancelled(true);

        Location location = player.getLocation();

        Vector velocity = location.getDirection();

        player.setFlying(false);
        player.setAllowFlight(false);

        player.setVelocity(velocity.multiply(multiplier).setY(impulseY));

        if (location.subtract(0, 1, 0).getBlock().getType().isSolid() || location.subtract(0, 2, 0).getBlock().getType().isSolid())
            player.playSound(location, XSound.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR.parseSound(), 1f, 1f);
        else
            player.playSound(location, XSound.BLOCK_FIRE_EXTINGUISH.parseSound(), 1f, 1f);

        player.setAllowFlight(true);
    }
}
