package org.jeasy.states.samples.volumecontrolbutton;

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

public class VolumeControlButtonMealy {

        public static void main(String[] args) throws FiniteStateMachineException {

                State novolume = new StateBuilder()
                                .name("NoVolume")
                                .build();
                State minvolume = new StateBuilder()
                                .name("MinVolume")
                                .build();
                State mediumvolume = new StateBuilder()
                                .name("MediumVolume")
                                .build();
                State maxvolume = new StateBuilder()
                                .name("MaxVolume")
                                .build();

                Set<State> states = new HashSet<>();
                states.add(novolume);
                states.add(minvolume);
                states.add(mediumvolume);
                states.add(maxvolume);

                Transition trans1 = new TransitionBuilder()
                                .name("Trans1")
                                .sourceState(novolume)
                                .eventType(VolumeUp.class)
                                .eventHandler(new Increase())
                                .targetState(minvolume)
                                .build();
                Transition trans2 = new TransitionBuilder()
                                .name("Trans2")
                                .sourceState(novolume)
                                .eventType(VolumeDown.class)
                                .eventHandler(new Beep())
                                .targetState(novolume)
                                .build();
                Transition trans3 = new TransitionBuilder()
                                .name("Trans3")
                                .sourceState(minvolume)
                                .eventType(VolumeUp.class)
                                .eventHandler(new Increase())
                                .targetState(mediumvolume)
                                .build();
                Transition trans4 = new TransitionBuilder()
                                .name("Trans4")
                                .sourceState(minvolume)
                                .eventType(VolumeDown.class)
                                .eventHandler(new Decrease())
                                .targetState(novolume)
                                .build();
                Transition trans5 = new TransitionBuilder()
                                .name("Trans5")
                                .sourceState(mediumvolume)
                                .eventType(VolumeUp.class)
                                .eventHandler(new Increase())
                                .targetState(maxvolume)
                                .build();
                Transition trans6 = new TransitionBuilder()
                                .name("Trans6")
                                .sourceState(mediumvolume)
                                .eventType(VolumeDown.class)
                                .eventHandler(new Decrease())
                                .targetState(minvolume)
                                .build();
                Transition trans7 = new TransitionBuilder()
                                .name("Trans7")
                                .sourceState(maxvolume)
                                .eventType(VolumeUp.class)
                                .eventHandler(new Beep())
                                .targetState(maxvolume)
                                .build();
                Transition trans8 = new TransitionBuilder()
                                .name("Trans8")
                                .sourceState(maxvolume)
                                .eventType(VolumeDown.class)
                                .eventHandler(new Decrease())
                                .targetState(mediumvolume)
                                .build();
                Transition trans9 = new TransitionBuilder()
                                .name("Trans9")
                                .sourceState(minvolume)
                                .eventType(Mute.class)
                                .eventHandler(new MuteVolume())
                                .targetState(novolume)
                                .build();
                Transition trans10 = new TransitionBuilder()
                                .name("Trans10")
                                .sourceState(mediumvolume)
                                .eventType(Mute.class)
                                .eventHandler(new MuteVolume())
                                .targetState(novolume)
                                .build();
                Transition trans11 = new TransitionBuilder()
                                .name("Trans11")
                                .sourceState(maxvolume)
                                .eventType(Mute.class)
                                .eventHandler(new MuteVolume())
                                .targetState(novolume)
                                .build();

                FiniteStateMachine fsm = new FiniteStateMachineBuilder(states, novolume)
                                .registerTransition(trans1)
                                .registerTransition(trans2)
                                .registerTransition(trans3)
                                .registerTransition(trans4)
                                .registerTransition(trans5)
                                .registerTransition(trans6)
                                .registerTransition(trans7)
                                .registerTransition(trans8)
                                .registerTransition(trans9)
                                .registerTransition(trans10)
                                .registerTransition(trans11)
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
                                case "volumeup":
                                        fsm.fire(new VolumeUp());
                                        break;
                                case "volumedown":
                                        fsm.fire(new VolumeDown());
                                        break;
                                case "mute":
                                        fsm.fire(new Mute());
                                        break;
                                default:
                                        System.out.println("Unknown event: " + input);
                        }

                        System.out.println("Current state: " + fsm.getCurrentState().getName());
                }
        }
}
