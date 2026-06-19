package org.jeasy.states.statemachine;

import java.util.Date;
import org.jeasy.states.api.EventHandler;

public class TempAtBoilingPoint implements EventHandler<EvBoilingTempReached> {

    public void handleEvent(EvBoilingTempReached event) {
        System.out.println("Notified about event '" + event.getName() + "' triggered at " + new Date(event.getTimestamp()));
    }

}
