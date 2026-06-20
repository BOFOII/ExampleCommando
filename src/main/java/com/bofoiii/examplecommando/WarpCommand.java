package com.bofoiii.examplecommando;

import com.bofoiii.commando.BaseCommand;
import com.bofoiii.commando.args.RawStringArgument;
import com.bofoiii.commando.constraint.InGameRequiredConstraint;
import cn.nukkit.command.CommandSender;
import cn.nukkit.plugin.Plugin;

import java.util.Map;

public class WarpCommand extends BaseCommand {
    public WarpCommand(Plugin plugin) {
        super(plugin, "warp", "Warp to location", new String[]{});
        this.addConstraint(new InGameRequiredConstraint(this));
    }

    @Override
    protected void prepare() {
        this.registerArgument(0, new RawStringArgument("location", false));
    }

    @Override
    public void onRun(CommandSender sender, String aliasUsed, Map<String, Object> args) {
        String location = (String) args.get("location");
        sender.sendMessage("Warping to: " + location);
    }
}
