/*
 * The MIT License
 *
 *  Copyright (c) 2020, Mahmoud Ben Hassine (mahmoud.benhassine@icloud.com)
 *
 *  Permission is hereby granted, free of charge, to any person obtaining a copy
 *  of this software and associated documentation files (the "Software"), to deal
 *  in the Software without restriction, including without limitation the rights
 *  to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 *  copies of the Software, and to permit persons to whom the Software is
 *  furnished to do so, subject to the following conditions:
 *
 *  The above copyright notice and this permission notice shall be included in
 *  all copies or substantial portions of the Software.
 *
 *  THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 *  IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 *  FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 *  AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 *  LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 *  OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 *  THE SOFTWARE.
 */
package org.jeasy.states.core;

import org.jeasy.states.api.Event;
import org.jeasy.states.api.EventHandler;
import org.jeasy.states.api.State;

/**
 * FSM state builder : this class should be used to build FSM state instances:
 *
 *
 * @author Rita Barbosa
 */
public class StateBuilder {

    private final StateImpl state;

    /**
     * Create a new {@link TransitionBuilder}.
     */
    public StateBuilder() {
        state = new StateImpl();
    }

    /**
     * Set the name of the transition.
     * 
     * @param name of the transition
     * @return FSM transition builder
     */
    public StateBuilder name(final String name) {
        state.setName(name);
        return this;
    }

    /**
     * Set the event handler of the transition.
     * 
     * @param eventHandler of the transition
     * @return FSM transition builder
     */
    public <E extends Event> StateBuilder eventHandler(final EventHandler<E> eventHandler) {
        state.setEventHandler(eventHandler);
        return this;
    }

    /**
     * Build a transition instance.
     * 
     * @return a transition instance.
     */
    public State build() {
        return state;
    }

}
