package me.zephi.kilo.boost;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.plugin.XPlugin;
import org.bukkit.entity.Player;

public class BoostCommand extends XCommand {
    public BoostCommand() {
        super("boost", "jump");

        this.setDescription("Toggle double jump boost or fly.");
        this.setUsage("/<command>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.PLAYER);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        Player player = handle.getPlayer();

        XPlugin plugin = handle.getPlugin();
        BoostHandler boostHandler = plugin.getHandler(BoostHandler.class);

        boolean toggle = boostHandler.toggleJump(player);
        String prettyToggle = toggle ? "<green>enabled</green>" : "<red>disabled</red>";

        handle.sendMessage("<green>You have %s boost mode.</green>", prettyToggle);

        return CommandStatus.NONE;
    }
}
