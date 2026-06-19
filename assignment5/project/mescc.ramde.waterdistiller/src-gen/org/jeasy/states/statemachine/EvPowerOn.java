package org.jeasy.states.statemachine;

import org.jeasy.states.api.AbstractEvent;

public class EvPowerOn extends AbstractEvent {

    public EvPowerOn() {
        super("EvPowerOn");
    }

    protected EvPowerOn(String name) {
        super(name);
    }

}
