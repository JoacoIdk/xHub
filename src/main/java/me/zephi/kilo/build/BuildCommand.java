package me.zephi.kilo.build;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.plugin.XPlugin;
import org.bukkit.entity.Player;

public class BuildCommand extends XCommand {
    public BuildCommand() {
        super("buildmode", "build");

        this.setDescription("Toggles build mode.");
        this.setUsage("/<command>");
        this.setPermission("kilo.command.build");
        this.setSenderTypes(SenderType.PLAYER);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        Player player = handle.getPlayer();

        XPlugin plugin = handle.getPlugin();
        BuildHandler buildHandler = plugin.getHandler(BuildHandler.class);

        String enabled = buildHandler.togglePlayer(player) ? "<green>enabled</green>" : "<red>disabled</red>";

        handle.sendMessage("<gold>You have %s build mode.</gold>", enabled);

        return CommandStatus.NONE;
    }
}
