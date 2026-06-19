package org.jeasy.states.statemachine;

import org.jeasy.states.api.AbstractEvent;

public class EvWaterLevelOK extends AbstractEvent {

    public EvWaterLevelOK() {
        super("EvWaterLevelOK");
    }

    protected EvWaterLevelOK(String name) {
        super(name);
    }

}
