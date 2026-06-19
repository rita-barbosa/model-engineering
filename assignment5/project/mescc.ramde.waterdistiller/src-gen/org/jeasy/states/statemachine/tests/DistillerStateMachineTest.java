package org.jeasy.states.statemachine.tests;

import org.jeasy.states.api.FiniteStateMachine;
import org.jeasy.states.api.FiniteStateMachineException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DistillerStateMachineTest {

    private FiniteStateMachine fsm;

    @BeforeEach
    public void setup() throws FiniteStateMachineException {
		State evaporating = new StateBuilder().name("evaporating").build();
		State residueremoval = new StateBuilder().name("residueremoval").build();
		State heating = new StateBuilder().name("heating").build();
		State cooldown = new StateBuilder().name("cooldown").build();
		State condensing = new StateBuilder().name("condensing").build();
		State off = new StateBuilder().name("off").build();
		State idle = new StateBuilder().name("idle").build();
		State filling = new StateBuilder().name("filling").build();
		State init = new StateBuilder().name("init").build();

        Set<State> states = new HashSet<>();
		states.add(evaporating);
		states.add(residueremoval);
		states.add(heating);
		states.add(cooldown);
		states.add(condensing);
		states.add(off);
		states.add(idle);
		states.add(filling);
		states.add(init);

    	Transition offtoidle = new TransitionBuilder()
        .name("OffToIdle")
        .sourceState(off)
		.eventType(EvPowerOn.class)
        .eventHandler(new PowerOn())
        .targetState(idle)
        .build();

    	Transition overheat = new TransitionBuilder()
        .name("Overheat")
        .sourceState(heating)
		.eventType(EvOverheat.class)
        .eventHandler(new PowerOff())
        .targetState(off)
        .build();

    	Transition cooldowntoidle = new TransitionBuilder()
        .name("CooldownToIdle")
        .sourceState(cooldown)
		.eventType(EvCooldownComplete.class)
        .eventHandler(new CooldownDone())
        .targetState(idle)
        .build();

    	Transition idletofilling = new TransitionBuilder()
        .name("IdleToFilling")
        .sourceState(idle)
		.eventType(EvStartFilling.class)
        .eventHandler(new WaterInserted())
        .targetState(filling)
        .build();

    	Transition evaporatingtocondensing = new TransitionBuilder()
        .name("EvaporatingToCondensing")
        .sourceState(evaporating)
		.eventType(EvEvaporationComplete.class)
        .eventHandler(new EvaporationDone())
        .targetState(condensing)
        .build();

    	Transition heatingtocondensing = new TransitionBuilder()
        .name("HeatingToCondensing")
        .sourceState(heating)
		.eventType(EvBoilingTempReached.class)
        .eventHandler(new TempAtBoilingPoint())
        .targetState(evaporating)
        .build();

    	Transition inittooff = new TransitionBuilder()
        .name("InitToOff")
        .sourceState(init)
        .targetState(off)
        .build();

    	Transition condensingtoresidueremoval = new TransitionBuilder()
        .name("CondensingToResidueRemoval")
        .sourceState(condensing)
		.eventType(EvCondensationComplete.class)
        .eventHandler(new CondensationDone())
        .targetState(residueremoval)
        .build();

    	Transition residueremovaltocooldown = new TransitionBuilder()
        .name("ResidueRemovalToCooldown")
        .sourceState(residueremoval)
		.eventType(EvResidueRemoved.class)
        .eventHandler(new ResidueCleared())
        .targetState(cooldown)
        .build();

    	Transition fillingtoheating = new TransitionBuilder()
        .name("FillingToHeating")
        .sourceState(filling)
		.eventType(EvWaterLevelOK.class)
        .eventHandler(new WaterTankFull())
        .targetState(heating)
        .build();

    	Transition idletooff = new TransitionBuilder()
        .name("IdleToOff")
        .sourceState(idle)
		.eventType(EvPowerOff.class)
        .eventHandler(new PowerOff())
        .targetState(off)
        .build();


		fsm = new FiniteStateMachineBuilder(states, init)
            .registerTransition(offtoidle)
            .registerTransition(overheat)
            .registerTransition(cooldowntoidle)
            .registerTransition(idletofilling)
            .registerTransition(evaporatingtocondensing)
            .registerTransition(heatingtocondensing)
            .registerTransition(inittooff)
            .registerTransition(condensingtoresidueremoval)
            .registerTransition(residueremovaltocooldown)
            .registerTransition(fillingtoheating)
            .registerTransition(idletooff)
            .build();
    }

    @Test
    public void testInitialState() {
        assertEquals("init", fsm.getCurrentState().getName());
    }

    @Test
    public void test_offtoidle() throws FiniteStateMachineException {
    	fsm.fire(new EvPowerOn());
        assertEquals("idle", fsm.getCurrentState().getName());
	}
    @Test
    public void test_overheat() throws FiniteStateMachineException {
    	fsm.fire(new EvOverheat());
        assertEquals("off", fsm.getCurrentState().getName());
	}
    @Test
    public void test_cooldowntoidle() throws FiniteStateMachineException {
    	fsm.fire(new EvCooldownComplete());
        assertEquals("idle", fsm.getCurrentState().getName());
	}
    @Test
    public void test_idletofilling() throws FiniteStateMachineException {
    	fsm.fire(new EvStartFilling());
        assertEquals("filling", fsm.getCurrentState().getName());
	}
    @Test
    public void test_evaporatingtocondensing() throws FiniteStateMachineException {
    	fsm.fire(new EvEvaporationComplete());
        assertEquals("condensing", fsm.getCurrentState().getName());
	}
    @Test
    public void test_heatingtocondensing() throws FiniteStateMachineException {
    	fsm.fire(new EvBoilingTempReached());
        assertEquals("evaporating", fsm.getCurrentState().getName());
	}
    @Test
    public void test_inittooff() throws FiniteStateMachineException {
        assertEquals("off", fsm.getCurrentState().getName());
	}
    @Test
    public void test_condensingtoresidueremoval() throws FiniteStateMachineException {
    	fsm.fire(new EvCondensationComplete());
        assertEquals("residueremoval", fsm.getCurrentState().getName());
	}
    @Test
    public void test_residueremovaltocooldown() throws FiniteStateMachineException {
    	fsm.fire(new EvResidueRemoved());
        assertEquals("cooldown", fsm.getCurrentState().getName());
	}
    @Test
    public void test_fillingtoheating() throws FiniteStateMachineException {
    	fsm.fire(new EvWaterLevelOK());
        assertEquals("heating", fsm.getCurrentState().getName());
	}
    @Test
    public void test_idletooff() throws FiniteStateMachineException {
    	fsm.fire(new EvPowerOff());
        assertEquals("off", fsm.getCurrentState().getName());
	}

}
