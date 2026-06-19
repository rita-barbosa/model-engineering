package org.jeasy.states.samples.lightswitch;

import org.jeasy.states.api.AbstractEvent;

class OffEvent extends AbstractEvent {

    public OffEvent() {
        super("OffEvent");
    }

    protected OffEvent(String name) {
        super(name);
    }
}