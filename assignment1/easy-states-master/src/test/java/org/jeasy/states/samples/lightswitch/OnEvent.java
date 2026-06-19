package org.jeasy.states.samples.lightswitch;

import org.jeasy.states.api.AbstractEvent;

class OnEvent extends AbstractEvent {

    public OnEvent() {
        super("OnEvent");
    }

    protected OnEvent(String name) {
        super(name);
    }
}