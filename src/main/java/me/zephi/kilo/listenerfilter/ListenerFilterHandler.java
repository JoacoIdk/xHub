package me.zephi.kilo.listenerfilter;

import me.zephi.kilo.listenerfilter.listener.ListenerAllowPlayerDamage;
import me.zephi.kilo.listenerfilter.listener.ListenerAllowRainFall;
import me.zephi.kilo.listenerfilter.listener.ListenerAllowSpawnCreatures;
import me.zephi.whiskey.api.config.DefaultConfigHandler;
import me.zephi.whiskey.api.config.XConfig;
import me.zephi.whiskey.api.event.DefaultEventHandler;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;

@Depend(dependencies = { "me.zephi.whiskey.api.config.DefaultConfigHandler", "me.zephi.whiskey.api.event.DefaultEventHandler" })
public class ListenerFilterHandler extends XHandler {
    private XConfig playerActionsConfiguration;

    @Override
    public void onLoad() {
        DefaultConfigHandler defaultConfigHandler = plugin.getHandler(DefaultConfigHandler.class);

        playerActionsConfiguration = defaultConfigHandler.getCacheConfig("listener-filter");
    }

    @Override
    public void onEnable() {
        DefaultEventHandler defaultEventHandler = plugin.getHandler(DefaultEventHandler.class);

        boolean allowSpawnCreatures = playerActionsConfiguration.getBoolean("allow-spawn-creatures", false);
        boolean allowRainFall = playerActionsConfiguration.getBoolean("allow-rain-fall", false);
        boolean allowPlayerDamage = playerActionsConfiguration.getBoolean("allow-player-damage", false);

        if (!allowSpawnCreatures)
            defaultEventHandler.registerListener(new ListenerAllowSpawnCreatures());

        if (!allowRainFall)
            defaultEventHandler.registerListener(new ListenerAllowRainFall());

        if (!allowPlayerDamage)
            defaultEventHandler.registerListener(new ListenerAllowPlayerDamage());
    }

    @Override
    public void onDisable() {
    }
}
