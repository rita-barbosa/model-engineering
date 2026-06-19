package org.jeasy.states.statemachine;

import org.jeasy.states.api.AbstractEvent;

public class EvCondensationComplete extends AbstractEvent {

    public EvCondensationComplete() {
        super("EvCondensationComplete");
    }

    protected EvCondensationComplete(String name) {
        super(name);
    }

}
