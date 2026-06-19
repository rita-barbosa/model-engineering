/*
 * The MIT License
 */
package org.jeasy.states.core;

import org.assertj.core.api.Assertions;
import org.jeasy.states.api.AbstractEvent;
import org.jeasy.states.api.State;
import org.jeasy.states.api.Transition;
import org.jeasy.states.api.Event;
import org.jeasy.states.api.EventHandler;
import org.jeasy.states.util.Utils;
import org.junit.Test;

public class TransitionImplTest {

    private final State s1 = new StateBuilder().name("s1").build();
    private final State s2 = new StateBuilder().name("s2").build();

    @Test
    public void whenTwoTransitionsHaveTheSameSourceStateAndTheSameTriggeringEvent_thenTheyShouldBeEqual() {
        Transition t1 = new TransitionBuilder().sourceState(s1).eventType(DummyEvent.class).build();
        Transition t2 = new TransitionBuilder().sourceState(s1).eventType(DummyEvent.class).build();

        Assertions.assertThat(t1)
                .isEqualTo(t2)
                .hasSameHashCodeAs(t2);
    }

    @Test
    public void whenTwoTransitionsHaveTheSameSourceStateButDifferentTriggeringEvent_thenTheyShouldNotBeEqual() {
        Transition t1 = new TransitionBuilder().sourceState(s1).eventType(DummyEvent.class).build();
        Transition t2 = new TransitionBuilder().sourceState(s1).eventType(AnotherDummyEvent.class).build();

        Assertions.assertThat(t1).isNotEqualTo(t2);
    }

    @Test
    public void whenTwoTransitionsHaveTheSameTriggeringEventButDifferentSourceState_thenTheyShouldNotBeEqual() {
        Transition t1 = new TransitionBuilder().sourceState(s1).eventType(DummyEvent.class).build();
        Transition t2 = new TransitionBuilder().sourceState(s2).eventType(DummyEvent.class).build();

        Assertions.assertThat(t1).isNotEqualTo(t2);
    }

    @Test
    public void whenTwoTransitionsHaveDifferentTriggeringEventsAndDifferentSourceStates_thenTheyShouldNotBeEqual() {
        Transition t1 = new TransitionBuilder().sourceState(s1).eventType(DummyEvent.class).build();
        Transition t2 = new TransitionBuilder().sourceState(s2).eventType(AnotherDummyEvent.class).build();

        Assertions.assertThat(t1).isNotEqualTo(t2);
    }

    @Test
    public void transitionShouldBeEqualToItself() {
        Transition t1 = new TransitionBuilder().sourceState(s1).eventType(DummyEvent.class).build();

        Assertions.assertThat(t1.equals(t1)).isTrue();
    }

    @Test
    public void transitionShouldNotBeEqualToNullOrDifferentType() {
        Transition t1 = new TransitionBuilder().sourceState(s1).eventType(DummyEvent.class).build();

        Assertions.assertThat(t1.equals(null)).isFalse();
        Assertions.assertThat(t1.equals("notATransition")).isFalse();
    }

    @Test
    public void defaultTransitionNameShouldBeUsedIfNotSet() {
        TransitionImpl<DummyEvent> t1 = new TransitionImpl<>();

        Assertions.assertThat(t1.getName()).isEqualTo(Utils.DEFAULT_TRANSITION_NAME);
    }

    @Test
    public void settersAndGettersShouldWorkCorrectly() {
        TransitionImpl<DummyEvent> t1 = new TransitionImpl<>();

        EventHandler<DummyEvent> handler = new TestEventHandler();

        t1.setName("customTransition");
        t1.setSourceState(s1);
        t1.setTargetState(s2);
        t1.setEventType(DummyEvent.class);
        t1.setEventHandler(handler);

        Assertions.assertThat(t1.getName()).isEqualTo("customTransition");
        Assertions.assertThat(t1.getSourceState()).isEqualTo(s1);
        Assertions.assertThat(t1.getTargetState()).isEqualTo(s2);
        Assertions.assertThat(t1.getEventType()).isEqualTo(DummyEvent.class);
        Assertions.assertThat(t1.getEventHandler()).isSameAs(handler);
    }

    @Test
    public void toStringShouldContainAllRelevantInformation() {
        EventHandler<DummyEvent> handler = new TestEventHandler();

        TransitionImpl<DummyEvent> t1 = new TransitionImpl<>();
        t1.setName("myTransition");
        t1.setSourceState(s1);
        t1.setTargetState(s2);
        t1.setEventType(DummyEvent.class);
        t1.setEventHandler(handler);

        String str = t1.toString();

        Assertions.assertThat(str)
                .contains("myTransition")
                .contains("s1")
                .contains("s2")
                .contains(DummyEvent.class.getName())
                .contains(handler.getClass().getName());
    }

    // --- Dummy Event + Handler ---
    private static class DummyEvent extends AbstractEvent { }
    private static class AnotherDummyEvent extends AbstractEvent { }

    private static class TestEventHandler implements EventHandler<DummyEvent> {
        @Override
        public void handleEvent(DummyEvent event) { /* no-op */ }
    }
}
