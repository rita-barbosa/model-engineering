package org.jeasy.states.statemachine;

import org.jeasy.states.api.AbstractEvent;

public class EvEvaporationComplete extends AbstractEvent {

    public EvEvaporationComplete() {
        super("EvEvaporationComplete");
    }

    protected EvEvaporationComplete(String name) {
        super(name);
    }

}
