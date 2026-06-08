package me.zephi.kilo;

import lombok.Getter;
import me.zephi.kilo.build.BuildHandler;
import me.zephi.kilo.boost.BoostHandler;
import me.zephi.kilo.listenerfilter.ListenerFilterHandler;
import me.zephi.kilo.scoreboard.ScoreboardHandler;
import me.zephi.whiskey.api.command.DefaultCommandHandler;
import me.zephi.whiskey.api.config.DefaultConfigHandler;
import me.zephi.whiskey.api.config.XConfig;
import me.zephi.whiskey.api.event.DefaultEventHandler;
import me.zephi.whiskey.api.hotbar.DefaultHotbarManager;
import me.zephi.whiskey.api.plugin.XPlugin;
import me.zephi.whiskey.api.scheduler.DefaultSchedulerHandler;
import me.zephi.whiskey.api.scoreboard.DefaultScoreboardHandler;

@Getter
public class Kilo extends XPlugin {
    private XConfig mainConfiguration;

    @Override
    public void onLoad() {

        // Register basic handlers

        registerHandler(DefaultConfigHandler.class);
        registerHandler(DefaultCommandHandler.class);
        registerHandler(DefaultEventHandler.class);
        //registerHandler(DefaultPacketHandler.class);
        registerHandler(DefaultSchedulerHandler.class);
        registerHandler(DefaultScoreboardHandler.class);
        registerHandler(DefaultHotbarManager.class);

        registerHandler(ListenerFilterHandler.class);
    }

    @Override
    public void onEnable() {

        // Load configuration

        DefaultConfigHandler defaultConfigHandler = getHandler(DefaultConfigHandler.class);

        mainConfiguration = defaultConfigHandler.getCacheConfig("config");

        // Register optional handlers

        if (mainConfiguration.getBoolean("handle-boost", true))
            registerHandler(BoostHandler.class);

        if (mainConfiguration.getBoolean("handle-build-mode", true))
            registerHandler(BuildHandler.class);

        if (mainConfiguration.getBoolean("handle-scoreboard", true))
            registerHandler(ScoreboardHandler.class);

        //if (mainConfiguration.getBoolean("handle-server-selector", true))
        //    registerHandler(null);
    }

    @Override
    public void onDisable() {}
}
