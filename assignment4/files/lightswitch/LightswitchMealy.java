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

public class LightswitchMealy {

        public static void main(String[] args) throws FiniteStateMachineException {

                State lightoff = new StateBuilder()
                                .name("Light Off")
                                .build();
                State lightondimmed = new StateBuilder()
                                .name("Light On - Dimmed")
                                .build();
                State lightonmedium = new StateBuilder()
                                .name("Light On - Medium")
                                .build();
                State lightonbright = new StateBuilder()
                                .name("Light On - Bright")
                                .build();

                Set<State> states = new HashSet<>();
                states.add(lightoff);
                states.add(lightondimmed);
                states.add(lightonmedium);
                states.add(lightonbright);

                Transition oneventbrightnesslowdimmed = new TransitionBuilder()
                                .name("OnEvent/brightnessLow (Dimmed)")
                                .sourceState(lightoff)
                                .eventType(OnEvent.class)
                                .eventHandler(new BrightnessLow())
                                .targetState(lightondimmed)
                                .build();
                Transition offeventbrightnessoffdimmed = new TransitionBuilder()
                                .name("OffEvent/brightnessOff (Dimmed)")
                                .sourceState(lightondimmed)
                                .eventType(OffEvent.class)
                                .eventHandler(new BrightnessOff())
                                .targetState(lightoff)
                                .build();
                Transition offeventbrightnessoffmedium = new TransitionBuilder()
                                .name("OffEvent/brightnessOff (Medium)")
                                .sourceState(lightonmedium)
                                .eventType(OffEvent.class)
                                .eventHandler(new BrightnessOff())
                                .targetState(lightoff)
                                .build();
                Transition offeventbrightnessoffbright = new TransitionBuilder()
                                .name("OffEvent/brightnessOff (Bright)")
                                .sourceState(lightonbright)
                                .eventType(OffEvent.class)
                                .eventHandler(new BrightnessOff())
                                .targetState(lightoff)
                                .build();
                Transition oneventbrightnessmedium = new TransitionBuilder()
                                .name("OnEvent/brightnessMedium")
                                .sourceState(lightondimmed)
                                .eventType(OnEvent.class)
                                .eventHandler(new BrightnessMedium())
                                .targetState(lightonmedium)
                                .build();
                Transition oneventbrightnesshigh = new TransitionBuilder()
                                .name("OnEvent/brightnessHigh")
                                .sourceState(lightonmedium)
                                .eventType(OnEvent.class)
                                .eventHandler(new BrightnessHigh())
                                .targetState(lightonbright)
                                .build();
                Transition oneventbrightnesslowbright = new TransitionBuilder()
                                .name("OnEvent/brightnessLow (Bright)")
                                .sourceState(lightonbright)
                                .eventType(OnEvent.class)
                                .eventHandler(new BrightnessLow())
                                .targetState(lightondimmed)
                                .build();

                FiniteStateMachine fsm = new FiniteStateMachineBuilder(states, lightoff)
                                .registerTransition(oneventbrightnesslowdimmed)
                                .registerTransition(offeventbrightnessoffdimmed)
                                .registerTransition(offeventbrightnessoffmedium)
                                .registerTransition(offeventbrightnessoffbright)
                                .registerTransition(oneventbrightnessmedium)
                                .registerTransition(oneventbrightnesshigh)
                                .registerTransition(oneventbrightnesslowbright)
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
                                case "onevent":
                                        fsm.fire(new OnEvent());
                                        break;
                                case "offevent":
                                        fsm.fire(new OffEvent());
                                        break;
                                default:
                                        System.out.println("Unknown event: " + input);
                        }

                        System.out.println("Current state: " + fsm.getCurrentState().getName());
                }
        }

}
