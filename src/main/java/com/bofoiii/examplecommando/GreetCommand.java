package com.bofoiii.examplecommando;

import com.bofoiii.commando.BaseCommand;
import com.bofoiii.commando.args.RawStringArgument;
import cn.nukkit.command.CommandSender;
import cn.nukkit.plugin.Plugin;

import java.util.Map;

public class GreetCommand extends BaseCommand {
    public GreetCommand(Plugin plugin) {
        super(plugin, "greet", "Greet someone", new String[]{});
    }

    @Override
    protected void prepare() {
        this.registerArgument(0, new RawStringArgument("name", true));
    }

    @Override
    public void onRun(CommandSender sender, String aliasUsed, Map<String, Object> args) {
        String name = (String) args.getOrDefault("name", "World");
        sender.sendMessage("Hello, " + name + "!");
    }
}
