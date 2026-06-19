package org.jeasy.states.statemachine;

import org.jeasy.states.api.AbstractEvent;

public class EvResidueRemoved extends AbstractEvent {

    public EvResidueRemoved() {
        super("EvResidueRemoved");
    }

    protected EvResidueRemoved(String name) {
        super(name);
    }

}
