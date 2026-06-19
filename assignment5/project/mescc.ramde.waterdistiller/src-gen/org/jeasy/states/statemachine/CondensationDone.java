package org.jeasy.states.statemachine;

import java.util.Date;
import org.jeasy.states.api.EventHandler;

public class CondensationDone implements EventHandler<EvCondensationComplete> {

    public void handleEvent(EvCondensationComplete event) {
        System.out.println("Notified about event '" + event.getName() + "' triggered at " + new Date(event.getTimestamp()));
    }

}
