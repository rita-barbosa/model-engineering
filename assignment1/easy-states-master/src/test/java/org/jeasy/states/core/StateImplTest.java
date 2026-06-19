package org.jeasy.states.core;

import org.jeasy.states.api.Event;
import org.jeasy.states.api.EventHandler;
import org.junit.Before;
import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class StateImplTest {

    private StateImpl<TestEvent> state;

    @Before
    public void setUp() {
        state = new StateImpl<>();
    }

    // --- Helper Event classes ---
    private static class TestEvent implements Event {
        @Override
        public String getName() {
            return "TestEvent";
        }

        @Override
        public long getTimestamp() {
            return System.currentTimeMillis();
        }
    }

    private static class AnotherEvent implements Event {
        @Override
        public String getName() {
            return "AnotherEvent";
        }

        @Override
        public long getTimestamp() {
            return System.currentTimeMillis();
        }
    }

    // --- Helper EventHandler ---
    private static class TestEventHandler implements EventHandler<TestEvent> {
        boolean called = false;

        @Override
        public void handleEvent(TestEvent event) {
            called = true;
        }
    }

    // -------------------------
    // Basic getters/setters
    // -------------------------

    @Test
    public void testNameGetterAndSetter() {
        state.setName("MyState");
        assertThat(state.getName()).isEqualTo("MyState");
    }

    @Test
    public void testEntryActionAssignment() {
        TestEventHandler handler = new TestEventHandler();
        state.setEventHandler(handler);
        assertThat(state.getEventHandler()).isSameAs(handler);
    }
    // -------------------------
    // Equality & hashCode
    // -------------------------

    @Test
    public void testEqualsAndHashCode_sameName() {
        StateImpl<TestEvent> other = new StateImpl<>();
        state.setName("S1");
        other.setName("S1");
        assertThat(state).isEqualTo(other);
        assertThat(state.hashCode()).isEqualTo(other.hashCode());
    }

    @Test
    public void testEqualsAndHashCode_differentName() {
        StateImpl<TestEvent> other = new StateImpl<>();
        state.setName("S1");
        other.setName("S2");
        assertThat(state).isNotEqualTo(other);
        assertThat(state.hashCode()).isNotEqualTo(other.hashCode());
    }

    @Test
    public void testEquals_self() {
        state.setName("S1");
        assertThat(state).isEqualTo(state);
    }

    @Test
    public void testEquals_nullOrOtherType() {
        state.setName("S1");
        assertThat(state).isNotEqualTo(null);
        assertThat(state).isNotEqualTo("NotAState");
    }

    // -------------------------
    // Entry/Exit action invocation
    // -------------------------

    @Test
    public void testEntryActionExecution() {
        TestEventHandler handler = new TestEventHandler();
        state.setEventHandler(handler);

        TestEvent event = new TestEvent();
        // Simulate FSM firing entry action
        try {
            ((EventHandler<TestEvent>) state.getEventHandler()).handleEvent(event);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        assertThat(handler.called).isTrue();
    }
}
