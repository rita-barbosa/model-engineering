package org.jeasy.states.samples.lightswitch;

import java.util.Date;

import org.jeasy.states.api.AbstractEvent;
import org.jeasy.states.api.EventHandler;

public class Brightness implements EventHandler<AbstractEvent> {
    private final String brightness;

    public Brightness(String brightness) {
        this.brightness = brightness;
    }

    public void handleEvent(AbstractEvent event) {
        System.out.println(
                "Notified about event '" + event.getName() + "' triggered at " + new Date(event.getTimestamp()));
        System.out.println("Light brightness set to: " + brightness);
    }
}
