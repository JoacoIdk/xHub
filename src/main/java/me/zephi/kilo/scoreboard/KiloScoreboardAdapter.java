package me.zephi.kilo.scoreboard;

import com.google.common.collect.Lists;
import me.zephi.kilo.boost.BoostHandler;
import me.zephi.kilo.build.BuildHandler;
import me.zephi.whiskey.api.plugin.XPlugin;
import me.zephi.whiskey.api.scoreboard.ScoreboardAdapter;
import org.bukkit.entity.Player;

import java.util.List;

public class KiloScoreboardAdapter implements ScoreboardAdapter {
    private XPlugin plugin;

    public KiloScoreboardAdapter(XPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getTitle(Player player) {
        return "&6&lHUB";
    }

    @Override
    public List<String> getLines(Player player) {
        List<String> lines = Lists.newArrayList();

        BoostHandler boostHandler = plugin.getHandler(BoostHandler.class);
        boolean isBoosted = !boostHandler.isIgnored(player);
        String prettyBoosted = isBoosted ? "&aenabled" : "&cdisabled";

        lines.add("&m                    &r");
        lines.add("&6Boost&7:&f " + prettyBoosted + "&r");

        if (player.hasPermission("kilo.command.build")) {
            BuildHandler buildHandler = plugin.getHandler(BuildHandler.class);
            boolean isBuilding = buildHandler.isEnabled(player);
            String prettyBuilding = isBuilding ? "&aenabled" : "&cdisabled";

            lines.add("&6Build&7:&f " + prettyBuilding + "&r");
        }

        lines.add("&r");
        lines.add("&7&ovetrus.gg&r");
        lines.add("&m                    &r");

        return lines;
    }
}
