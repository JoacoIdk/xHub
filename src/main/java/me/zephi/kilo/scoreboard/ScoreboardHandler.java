package me.zephi.kilo.scoreboard;

import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;
import me.zephi.whiskey.api.scoreboard.DefaultScoreboardHandler;

@Depend(dependencies = { "me.zephi.whiskey.api.scoreboard.DefaultScoreboardHandler" })
public class ScoreboardHandler extends XHandler {
    @Override
    public void onLoad() {}

    @Override
    public void onEnable() {
        DefaultScoreboardHandler defaultScoreboardHandler = plugin.getHandler(DefaultScoreboardHandler.class);

        defaultScoreboardHandler.setAdapter(new KiloScoreboardAdapter(plugin));
    }

    @Override
    public void onDisable() {}
}
