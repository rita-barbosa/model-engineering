package org.jeasy.states.statemachine;

import org.jeasy.states.api.AbstractEvent;

public class EvOverheat extends AbstractEvent {

    public EvOverheat() {
        super("EvOverheat");
    }

    protected EvOverheat(String name) {
        super(name);
    }

}
