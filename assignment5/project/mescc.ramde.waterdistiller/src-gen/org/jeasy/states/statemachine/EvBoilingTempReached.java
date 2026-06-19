package org.jeasy.states.statemachine;

import org.jeasy.states.api.AbstractEvent;

public class EvBoilingTempReached extends AbstractEvent {

    public EvBoilingTempReached() {
        super("EvBoilingTempReached");
    }

    protected EvBoilingTempReached(String name) {
        super(name);
    }

}
