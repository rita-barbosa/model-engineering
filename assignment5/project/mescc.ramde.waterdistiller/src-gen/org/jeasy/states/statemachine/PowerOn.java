package org.jeasy.states.statemachine;

import java.util.Date;
import org.jeasy.states.api.EventHandler;

public class PowerOn implements EventHandler<EvPowerOn> {

    public void handleEvent(EvPowerOn event) {
        System.out.println("Notified about event '" + event.getName() + "' triggered at " + new Date(event.getTimestamp()));
    }

}
