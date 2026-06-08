package me.zephi.kilo.boost;

import com.google.common.collect.Lists;
import me.zephi.whiskey.api.command.DefaultCommandHandler;
import me.zephi.whiskey.api.config.DefaultConfigHandler;
import me.zephi.whiskey.api.config.XConfig;
import me.zephi.whiskey.api.event.DefaultEventHandler;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.UUID;

@Depend(dependencies = { "me.zephi.whiskey.api.event.DefaultEventHandler", "me.zephi.whiskey.api.config.DefaultConfigHandler", "me.zephi.whiskey.api.command.DefaultCommandHandler" })
public class BoostHandler extends XHandler {
    private XConfig jumpConfiguration;
    private List<UUID> ignored;

    @Override
    public void onLoad() {
        DefaultConfigHandler defaultConfigHandler = plugin.getHandler(DefaultConfigHandler.class);

        jumpConfiguration = defaultConfigHandler.getCacheConfig("boost");

        ignored = Lists.newArrayList();
    }

    @Override
    public void onEnable() {
        DefaultCommandHandler defaultCommandHandler = plugin.getHandler(DefaultCommandHandler.class);

        defaultCommandHandler.registerCommand(new BoostCommand());

        DefaultEventHandler defaultEventHandler = plugin.getHandler(DefaultEventHandler.class);

        double multiplier = jumpConfiguration.getDouble("multiplier", 1.3);
        double impulse = jumpConfiguration.getDouble("impulse", 0.4);
        boolean permissionRequired = jumpConfiguration.getBoolean("permission-required", false);

        defaultEventHandler.registerListener(new BoostListener(this, multiplier, impulse, permissionRequired));
    }

    @Override
    public void onDisable() {}

    public boolean toggleJump(Player player) {
        UUID id = player.getUniqueId();
        boolean toggle = ignored.contains(id);

        if (toggle)
            ignored.remove(id);
        else
            ignored.add(id);

        return toggle;
    }

    public boolean isIgnored(Player player) {
        return ignored.contains(player.getUniqueId());
    }
}
