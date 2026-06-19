package org.jeasy.states.statemachine;

import java.util.Date;
import org.jeasy.states.api.EventHandler;

public class EvaporationDone implements EventHandler<EvEvaporationComplete> {

    public void handleEvent(EvEvaporationComplete event) {
        System.out.println("Notified about event '" + event.getName() + "' triggered at " + new Date(event.getTimestamp()));
    }

}
