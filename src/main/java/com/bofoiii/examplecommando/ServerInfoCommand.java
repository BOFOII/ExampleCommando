package com.bofoiii.examplecommando;

import com.bofoiii.commando.BaseCommand;
import com.bofoiii.commando.constraint.ConsoleRequiredConstraint;
import cn.nukkit.Server;
import cn.nukkit.command.CommandSender;
import cn.nukkit.plugin.Plugin;

import java.util.Map;

public class ServerInfoCommand extends BaseCommand {
    public ServerInfoCommand(Plugin plugin) {
        super(plugin, "serverinfo", "Show server info (console only)", new String[]{});
        this.addConstraint(new ConsoleRequiredConstraint(this));
    }

    @Override
    protected void prepare() {
    }

    @Override
    public void onRun(CommandSender sender, String aliasUsed, Map<String, Object> args) {
        Server server = Server.getInstance();
        sender.sendMessage("=== Server Info ===");
        sender.sendMessage("Online players: " + server.getOnlinePlayers().size());
        sender.sendMessage("TPS: " + server.getTicksPerSecond());
    }
}
