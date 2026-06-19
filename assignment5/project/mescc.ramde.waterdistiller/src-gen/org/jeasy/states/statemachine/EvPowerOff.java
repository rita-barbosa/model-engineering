package org.jeasy.states.statemachine;

import org.jeasy.states.api.AbstractEvent;

public class EvPowerOff extends AbstractEvent {

    public EvPowerOff() {
        super("EvPowerOff");
    }

    protected EvPowerOff(String name) {
        super(name);
    }

}
