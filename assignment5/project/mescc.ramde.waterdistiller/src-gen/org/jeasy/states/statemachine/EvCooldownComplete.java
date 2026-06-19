package org.jeasy.states.statemachine;

import org.jeasy.states.api.AbstractEvent;

public class EvCooldownComplete extends AbstractEvent {

    public EvCooldownComplete() {
        super("EvCooldownComplete");
    }

    protected EvCooldownComplete(String name) {
        super(name);
    }

}
