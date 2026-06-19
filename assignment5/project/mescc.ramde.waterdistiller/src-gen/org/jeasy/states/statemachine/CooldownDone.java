package org.jeasy.states.statemachine;

import java.util.Date;
import org.jeasy.states.api.EventHandler;

public class CooldownDone implements EventHandler<EvCooldownComplete> {

    public void handleEvent(EvCooldownComplete event) {
        System.out.println("Notified about event '" + event.getName() + "' triggered at " + new Date(event.getTimestamp()));
    }

}
