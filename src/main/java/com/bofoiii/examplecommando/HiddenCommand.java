package com.bofoiii.examplecommando;

import com.bofoiii.commando.BaseCommand;
import com.bofoiii.commando.args.BooleanArgument;
import com.bofoiii.commando.constraint.InGameRequiredConstraint;
import cn.nukkit.command.CommandSender;
import cn.nukkit.plugin.Plugin;

import java.util.Map;

public class HiddenCommand extends BaseCommand {
    public HiddenCommand(Plugin plugin) {
        super(plugin, "hidden", "Toggle hidden mode", new String[]{});
        this.addConstraint(new InGameRequiredConstraint(this));
    }

    @Override
    protected void prepare() {
        this.registerArgument(0, new BooleanArgument("enable", true));
    }

    @Override
    public void onRun(CommandSender sender, String aliasUsed, Map<String, Object> args) {
        Boolean enable = (Boolean) args.get("enable");
        if (enable == null) {
            sender.sendMessage("Usage: /hidden [true|false]");
        } else {
            sender.sendMessage("Hidden mode " + (enable ? "enabled" : "disabled") + "!");
        }
    }
}
