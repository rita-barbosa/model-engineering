package org.jeasy.states.statemachine;

import java.util.Date;
import org.jeasy.states.api.EventHandler;

public class ResidueCleared implements EventHandler<EvResidueRemoved> {

    public void handleEvent(EvResidueRemoved event) {
        System.out.println("Notified about event '" + event.getName() + "' triggered at " + new Date(event.getTimestamp()));
    }

}
