package com.bofoiii.examplecommando;

import cn.nukkit.plugin.PluginBase;

public class ExampleCommando extends PluginBase {
    @Override
    public void onEnable() {
        this.getServer().getCommandMap().register("example", new GreetCommand(this));
        this.getServer().getCommandMap().register("example", new WarpCommand(this));
        this.getServer().getCommandMap().register("example", new EchoCommand(this));
        this.getServer().getCommandMap().register("example", new ServerInfoCommand(this));
        this.getServer().getCommandMap().register("example", new HiddenCommand(this));
        this.getLogger().info("ExampleCommando enabled!");
    }
}
