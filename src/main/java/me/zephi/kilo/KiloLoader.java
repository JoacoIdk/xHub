package me.zephi.kilo;

import me.zephi.whiskey.api.plugin.XPlugin;
import me.zephi.whiskey.api.plugin.XPluginLoader;

public final class KiloLoader extends XPluginLoader {
    @Override
    public Class<? extends XPlugin> getPluginClass() {
        return Kilo.class;
    }
}
