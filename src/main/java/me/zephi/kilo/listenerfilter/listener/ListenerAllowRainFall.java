package me.zephi.kilo.listenerfilter.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.weather.WeatherChangeEvent;

public class ListenerAllowRainFall implements Listener {
    @EventHandler
    public void onWeatherChange(WeatherChangeEvent e) {
        if (!e.toWeatherState())
            return;

        e.setCancelled(true);
    }
}
