package org.jeasy.states.statemachine;

import org.jeasy.states.api.FiniteStateMachine;
import org.jeasy.states.api.FiniteStateMachineException;
import org.jeasy.states.api.State;
import org.jeasy.states.api.Transition;
import org.jeasy.states.core.FiniteStateMachineBuilder;
import org.jeasy.states.core.StateBuilder;
import org.jeasy.states.core.TransitionBuilder;
import org.jeasy.states.api.AbstractEvent;
import org.jeasy.states.api.EventHandler;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.Date;

public class DistillerStateMachine {

    public static void main(String[] args) throws FiniteStateMachineException {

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


			FiniteStateMachine fsm = new FiniteStateMachineBuilder(states, init)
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
			Scanner scanner = new Scanner(System.in);
	        System.out.println("Initial state: " + fsm.getCurrentState().getName());
	        System.out.println("Commands: type event name or 'q' to quit");
	
	        while (true) {
	            String input = scanner.nextLine().trim();
	            if (input.equalsIgnoreCase("q")) {
	                System.out.println("Exiting...");
	                break;
	            }
	
	            switch (input.toLowerCase()) {
				    case "TempAtBoilingPoint":
				        fsm.fire(new TempAtBoilingPoint());
				        break;
				    case "PowerOff":
				        fsm.fire(new PowerOff());
				        break;
				    case "CooldownDone":
				        fsm.fire(new CooldownDone());
				        break;
				    case "ResidueCleared":
				        fsm.fire(new ResidueCleared());
				        break;
				    case "EvaporationDone":
				        fsm.fire(new EvaporationDone());
				        break;
				    case "CondensationDone":
				        fsm.fire(new CondensationDone());
				        break;
				    case "PowerOn":
				        fsm.fire(new PowerOn());
				        break;
				    case "WaterInserted":
				        fsm.fire(new WaterInserted());
				        break;
				    case "WaterTankFull":
				        fsm.fire(new WaterTankFull());
				        break;
	                default:
	                    System.out.println("Unknown event: " + input);
	            }
	
	            System.out.println("Current state: " + fsm.getCurrentState().getName());
	        }
	    }
	}
			
