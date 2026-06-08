package me.zephi.kilo.build;

import com.google.common.collect.Lists;
import me.zephi.whiskey.api.command.DefaultCommandHandler;
import me.zephi.whiskey.api.event.DefaultEventHandler;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.UUID;

@Depend(dependencies = { "me.zephi.whiskey.api.command.DefaultCommandHandler", "me.zephi.whiskey.api.event.DefaultEventHandler" })
public class BuildHandler extends XHandler {
    private List<UUID> buildMode;

    @Override
    public void onLoad() {
        buildMode = Lists.newArrayList();
    }

    @Override
    public void onEnable() {
        DefaultCommandHandler defaultCommandHandler = plugin.getHandler(DefaultCommandHandler.class);

        defaultCommandHandler.registerCommand(new BuildCommand());

        DefaultEventHandler defaultEventHandler = plugin.getHandler(DefaultEventHandler.class);

        defaultEventHandler.registerListener(new BuildListener(this));
    }

    @Override
    public void onDisable() {}

    public boolean togglePlayer(Player player) {
        UUID id = player.getUniqueId();
        boolean toggled = buildMode.contains(id);

        if (toggled)
            buildMode.remove(id);
        else
            buildMode.add(id);

        return !toggled;
    }

    public boolean isEnabled(Player player) {
        return buildMode.contains(player.getUniqueId());
    }
}
