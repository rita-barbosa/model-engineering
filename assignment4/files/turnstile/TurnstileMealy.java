package org.jeasy.states.samples.turnstile;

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

public class TurnstileMealy {

        public static void main(String[] args) throws FiniteStateMachineException {

                State locked = new StateBuilder()
                                .name("Locked")
                                .build();
                State unlocked = new StateBuilder()
                                .name("Unlocked")
                                .build();

                Set<State> states = new HashSet<>();
                states.add(locked);
                states.add(unlocked);

                Transition unlock = new TransitionBuilder()
                                .name("Unlock")
                                .sourceState(locked)
                                .eventType(CoinEvent.class)
                                .eventHandler(new Unlock())
                                .targetState(unlocked)
                                .build();
                Transition pushlocked = new TransitionBuilder()
                                .name("PushLocked")
                                .sourceState(locked)
                                .eventType(PushEvent.class)
                                .eventHandler(new Lock())
                                .targetState(locked)
                                .build();
                Transition lock = new TransitionBuilder()
                                .name("Lock")
                                .sourceState(unlocked)
                                .eventType(PushEvent.class)
                                .eventHandler(new Lock())
                                .targetState(locked)
                                .build();
                Transition coinunlocked = new TransitionBuilder()
                                .name("CoinUnlocked")
                                .sourceState(unlocked)
                                .eventType(CoinEvent.class)
                                .eventHandler(new Unlock())
                                .targetState(unlocked)
                                .build();

                FiniteStateMachine fsm = new FiniteStateMachineBuilder(states, locked)
                                .registerTransition(unlock)
                                .registerTransition(pushlocked)
                                .registerTransition(lock)
                                .registerTransition(coinunlocked)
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
                                case "coinevent":
                                        fsm.fire(new CoinEvent());
                                        break;
                                case "pushevent":
                                        fsm.fire(new PushEvent());
                                        break;
                                default:
                                        System.out.println("Unknown event: " + input);
                        }

                        System.out.println("Current state: " + fsm.getCurrentState().getName());
                }
        }
}
