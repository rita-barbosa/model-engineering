package org.jeasy.states.samples.lightswitch;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import org.jeasy.states.api.FiniteStateMachine;
import org.jeasy.states.api.FiniteStateMachineException;
import org.jeasy.states.api.Transition;
import org.jeasy.states.api.State;
import org.jeasy.states.core.FiniteStateMachineBuilder;
import org.jeasy.states.core.StateBuilder;
import org.jeasy.states.core.TransitionBuilder;

public class MooreLightSwitch {

        public static void main(String[] args) throws FiniteStateMachineException {

                // Define states with entry actions (Moore machine style)
                State lightOff = new StateBuilder()
                                .name("Light Off")
                                .eventHandler(new Brightness("Off"))
                                .build();

                State lightDimmed = new StateBuilder()
                                .name("Light On - Dimmed")
                                .eventHandler(new Brightness("Low"))
                                .build();

                State lightMedium = new StateBuilder()
                                .name("Light On - Medium")
                                .eventHandler(new Brightness("Medium"))
                                .build();

                State lightBright = new StateBuilder()
                                .name("Light On - Bright")
                                .eventHandler(new Brightness("High"))
                                .build();

                Set<State> states = new HashSet<>();
                states.add(lightOff);
                states.add(lightDimmed);
                states.add(lightMedium);
                states.add(lightBright);

                // Define transitions
                Transition t1 = new TransitionBuilder()
                                .name("OFF -> Dimmed")
                                .sourceState(lightOff)
                                .eventType(OnEvent.class)
                                .targetState(lightDimmed)
                                .build();

                Transition t2 = new TransitionBuilder()
                                .name("Dimmed -> Off")
                                .sourceState(lightDimmed)
                                .eventType(OffEvent.class)
                                .targetState(lightOff)
                                .build();

                Transition t3 = new TransitionBuilder()
                                .name("Dimmed -> Medium")
                                .sourceState(lightDimmed)
                                .eventType(OnEvent.class)
                                .targetState(lightMedium)
                                .build();

                Transition t4 = new TransitionBuilder()
                                .name("Medium -> Off")
                                .sourceState(lightMedium)
                                .eventType(OffEvent.class)
                                .targetState(lightOff)
                                .build();

                Transition t5 = new TransitionBuilder()
                                .name("Medium -> Bright")
                                .sourceState(lightMedium)
                                .eventType(OnEvent.class)
                                .targetState(lightBright)
                                .build();

                Transition t6 = new TransitionBuilder()
                                .name("Bright -> Off")
                                .sourceState(lightBright)
                                .eventType(OffEvent.class)
                                .targetState(lightOff)
                                .build();

                Transition t7 = new TransitionBuilder()
                                .name("Bright -> Dimmed")
                                .sourceState(lightBright)
                                .eventType(OnEvent.class)
                                .targetState(lightDimmed)
                                .build();

                // Build FSM
                FiniteStateMachine fsm = new FiniteStateMachineBuilder(states, lightOff)
                                .registerTransition(t1)
                                .registerTransition(t2)
                                .registerTransition(t3)
                                .registerTransition(t4)
                                .registerTransition(t5)
                                .registerTransition(t6)
                                .registerTransition(t7)
                                .build();

                // Fire events interactively
                Scanner scanner = new Scanner(System.in);
                System.out.println("Light initial state: " + fsm.getCurrentState().getName());
                System.out.println("Commands: ON [o], OFF [f], QUIT [q]");

                while (true) {
                        String input = scanner.nextLine().trim().toLowerCase();
                        if (input.equals("o")) {
                                fsm.fire(new OnEvent());
                        } else if (input.equals("f")) {
                                fsm.fire(new OffEvent());
                        } else if (input.equals("q")) {
                                System.out.println("Exiting...");
                                break;
                        }
                        System.out.println("Current state: " + fsm.getCurrentState().getName());
                }
        }
}
