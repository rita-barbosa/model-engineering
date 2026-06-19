package org.jeasy.states.statemachine;

import org.jeasy.states.api.AbstractEvent;

public class EvStartFilling extends AbstractEvent {

    public EvStartFilling() {
        super("EvStartFilling");
    }

    protected EvStartFilling(String name) {
        super(name);
    }

}
