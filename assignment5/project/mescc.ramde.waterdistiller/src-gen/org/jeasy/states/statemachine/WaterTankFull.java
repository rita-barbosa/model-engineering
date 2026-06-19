package org.jeasy.states.statemachine;

import java.util.Date;
import org.jeasy.states.api.EventHandler;

public class WaterTankFull implements EventHandler<EvWaterLevelOK> {

    public void handleEvent(EvWaterLevelOK event) {
        System.out.println("Notified about event '" + event.getName() + "' triggered at " + new Date(event.getTimestamp()));
    }

}
