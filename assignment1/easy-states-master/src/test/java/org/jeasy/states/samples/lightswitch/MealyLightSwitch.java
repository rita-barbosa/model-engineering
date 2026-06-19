package org.jeasy.states.samples.lightswitch;

import org.jeasy.states.api.FiniteStateMachine;
import org.jeasy.states.api.FiniteStateMachineException;
import org.jeasy.states.api.State;
import org.jeasy.states.api.Transition;
import org.jeasy.states.core.FiniteStateMachineBuilder;
import org.jeasy.states.core.StateBuilder;
import org.jeasy.states.core.TransitionBuilder;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class MealyLightSwitch {

        public static void main(String[] args) throws FiniteStateMachineException {

                State lightOff = new StateBuilder()
                                .name("Light Off")
                                .build();

                State lightDimmed = new StateBuilder()
                                .name("Light On - Dimmed")
                                .build();

                State lightMedium = new StateBuilder()
                                .name("Light On - Medium")
                                .build();

                State lightBright = new StateBuilder()
                                .name("Light On - Bright")
                                .build();

                Set<State> states = new HashSet<>();
                states.add(lightOff);
                states.add(lightDimmed);
                states.add(lightMedium);
                states.add(lightBright);

                Transition t1 = new TransitionBuilder()
                                .name("OFF -> Dimmed")
                                .sourceState(lightOff)
                                .eventType(OnEvent.class)
                                .eventHandler(new Brightness("brightnessLow"))
                                .targetState(lightDimmed)
                                .build();

                Transition t2 = new TransitionBuilder()
                                .name("Dimmed -> Off")
                                .sourceState(lightDimmed)
                                .eventType(OffEvent.class)
                                .eventHandler(new Brightness("brightnessOff"))
                                .targetState(lightOff)
                                .build();

                Transition t3 = new TransitionBuilder()
                                .name("Dimmed -> Medium")
                                .sourceState(lightDimmed)
                                .eventType(OnEvent.class)
                                .eventHandler(new Brightness("brightnessMedium"))
                                .targetState(lightMedium)
                                .build();

                Transition t4 = new TransitionBuilder()
                                .name("Medium -> Off")
                                .sourceState(lightMedium)
                                .eventType(OffEvent.class)
                                .eventHandler(new Brightness("brightnessOff"))
                                .targetState(lightOff)
                                .build();

                Transition t5 = new TransitionBuilder()
                                .name("Medium -> Bright")
                                .sourceState(lightMedium)
                                .eventType(OnEvent.class)
                                .eventHandler(new Brightness("brightnessHigh"))
                                .targetState(lightBright)
                                .build();

                Transition t6 = new TransitionBuilder()
                                .name("Bright -> Off")
                                .sourceState(lightBright)
                                .eventType(OffEvent.class)
                                .eventHandler(new Brightness("brightnessOff"))
                                .targetState(lightOff)
                                .build();

                Transition t7 = new TransitionBuilder()
                                .name("Bright -> Dimmed")
                                .sourceState(lightBright)
                                .eventType(OnEvent.class)
                                .eventHandler(new Brightness("brightnessLow"))
                                .targetState(lightDimmed)
                                .build();

                FiniteStateMachine fsm = new FiniteStateMachineBuilder(states, lightOff)
                                .registerTransition(t1)
                                .registerTransition(t2)
                                .registerTransition(t3)
                                .registerTransition(t4)
                                .registerTransition(t5)
                                .registerTransition(t6)
                                .registerTransition(t7)
                                .build();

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
