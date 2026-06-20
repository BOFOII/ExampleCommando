package com.bofoiii.examplecommando;

import com.bofoiii.commando.BaseCommand;
import cn.nukkit.command.CommandSender;
import cn.nukkit.plugin.Plugin;

import java.util.Map;

public class EchoCommand extends BaseCommand {
    public EchoCommand(Plugin plugin) {
        super(plugin, "echo", "Echo a message back", new String[]{});
    }

    @Override
    protected void prepare() {
    }

    @Override
    public void onRun(CommandSender sender, String aliasUsed, Map<String, Object> args) {
        sender.sendMessage("Echo!");
    }
}
