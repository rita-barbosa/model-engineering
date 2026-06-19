# RAMDE: Assignment 4 - Report

## Introduction

The purpose of this assignment was to provide a practical platform for students to become familiar with model-to-text transformation concepts using Eclipse Papyrus and Acceleo.
Through this exercise, students gained hands-on experience in generating executable source code and visualization files directly from formal models, reinforcing the link between abstract metamodels and concrete software implementations.

## Problem

The assignment required students to design and implement models for both Moore and Mealy state machines.
These models were then used as inputs to code generation templates developed in Acceleo, which produced:

* PlantUML diagrams representing the structural and behavioral aspects of the state machines.
* Java source code implementations using the Easy-States library to simulate the finite-state machine (FSM) behavior at runtime.

The challenge was to ensure that the transformations correctly interpreted the metamodels, produced syntactically valid Java and PUML files, and maintained the semantics of the modeled behavior.

## Requirements for the Assignment

Following the guidelines presented during the lectures, the assignment consisted of the following key tasks:

1. Create a project to execute model transformations in any model expressed according to the metamodel developed in P3
2. Generate a PlantUML source file depicting the model received as input
3. Generate executable Java code corresponding to the model received as input and that reuses the Easy-States library

## Solution Design

The design of the solution followed a model-to-text transformation pipeline. The process can be summarized in three main stages:

1. Metamodel and Model Definition:

   * The Mealy and Moore state machine metamodels, defined in Assignment 3, were reused to ensure consistency.

2. Acceleo Template Structure:

   * Separate Acceleo modules were developed for PlantUML and Java code generation.
   * Each template used the input model's structural elements (states, transitions, events) and mapped them into text representations.
   * Queries and helper functions were added to handle naming conventions, sanitization, and path generation.

3. Integration with Easy-States Library:

   * The generated Java code constructs FSMs using the FiniteStateMachineBuilder, StateBuilder, and TransitionBuilder classes.
   * Input events are captured interactively through the console, allowing runtime simulation of the modeled behavior.

## Solution Implementation

## Mealy

### Mealy PUML Generation

```
[comment encoding = UTF-8 /]
[module generatePlantUML('http://www.example.org/mealystatemachine')]

[template public generatePlantUML(aMealyStateMachine : MealyStateMachine)]
[file (aMealyStateMachine.name.concat('Mealy.puml'), false, 'UTF-8')]

@startuml

[for (s : State | aMealyStateMachine.states) separator('\n')]
state "[s.name/]" as [s.name.replaceAll(' ', '').replaceAll('-', '')/]
[/for]

['['/]*[']'/] --> [aMealyStateMachine.states->select(s | s.isInitialNode = true)->first().name.replaceAll(' ', '').replaceAll('-', '')/]

[for (t : Transition | aMealyStateMachine.transitions) separator('\n')]
[t.source.name.replaceAll(' ', '').replaceAll('-', '')/] --> [t.target.name.replaceAll(' ', '').replaceAll('-', '')/] : [t.event.name/]/[t.output.name/]
[/for]

@enduml


[/file]
[/template]
```

### Mealy Java Code Generation

```
[comment encoding = UTF-8 /]
[module generateJava('http://www.example.org/mealystatemachine')]

[template public generateJava(aMealyStateMachine : MealyStateMachine)]
[file (aMealyStateMachine.classJavaFullFileName(), false, 'UTF-8')]
package [aMealyStateMachine.javaDefaultPackage()/];

import org.jeasy.states.api.FiniteStateMachine;
import org.jeasy.states.api.FiniteStateMachineException;
import org.jeasy.states.api.State;
import org.jeasy.states.api.Transition;
import org.jeasy.states.core.FiniteStateMachineBuilder;
import org.jeasy.states.core.StateBuilder;
import org.jeasy.states.core.TransitionBuilder;
import org.jeasy.states.api.EventHandler;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.Date;

public class [aMealyStateMachine.className()/] {

    public static void main(String['['/][']'/] args) throws FiniteStateMachineException {

        [for (s : State | aMealyStateMachine.states)]
        State [s.cleanedName()/] = new StateBuilder()
            .name("[s.name/]")
            .build();
        [/for]

        Set<State> states = new HashSet<>();
        [for (s : State | aMealyStateMachine.states)]
        states.add([s.cleanedName()/]);
        [/for]

        [for (t : Transition | aMealyStateMachine.transitions)]
        Transition [t.cleanedName()/] = new TransitionBuilder()
            .name("[t.name/]")
            .sourceState([t.source.cleanedName()/])
            .eventType([t.event.name/].class)
            [if (t.output <> null)]
            .eventHandler(new [t.output.name/]())
            [/if]
            .targetState([t.target.cleanedName()/])
            .build();
        [/for]

        FiniteStateMachine fsm = new FiniteStateMachineBuilder(states, [aMealyStateMachine.initialStateName()/])
        [for (t : Transition | aMealyStateMachine.transitions)]
            .registerTransition([t.cleanedName()/])
        [/for]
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
            [for (e : Event | aMealyStateMachine.events)]
                case "[e.name.toLowerCase()/]":
                    fsm.fire(new [e.name/]());
                    break;
            [/for]
                default:
                    System.out.println("Unknown event: " + input);
            }

            System.out.println("Current state: " + fsm.getCurrentState().getName());
        }
    }
}
[/file]
[/template]


[query protected javaDefaultPackage(aMealyStateMachine : MealyStateMachine) : String =
    'org.jeasy.states.samples.'.concat(aMealyStateMachine.name.toLowerCase().replaceAll('[^a-zA-Z0-9]', ''))
/]

[query protected className(aMealyStateMachine : MealyStateMachine) : String =
    aMealyStateMachine.name.replaceAll('[^a-zA-Z0-9]', '').replaceAll(' ', '').concat('Mealy')
/]

[query protected classJavaFileName(aMealyStateMachine : MealyStateMachine) : String =
    aMealyStateMachine.className().concat('.java')
/]

[query protected classJavaFullFileName(aMealyStateMachine : MealyStateMachine) : String =
    '/'.concat(aMealyStateMachine.javaDefaultPackage().replaceAll('\\.', '/')).concat('/').concat(aMealyStateMachine.classJavaFileName())
/]

[query protected cleanedName(s : State) : String =
    s.name.replaceAll('[^a-zA-Z0-9]', '').toLowerCase()
/]

[query protected cleanedName(t : Transition) : String =
    t.name.replaceAll('[^a-zA-Z0-9]', '').toLowerCase()
/]

[query protected initialStateName(aMealyStateMachine : MealyStateMachine) : String =
    aMealyStateMachine.states->select(s | s.isInitialNode = true)->first().cleanedName()
/]
```

## Moore

### Moore PUML Generation

```
[comment encoding = UTF-8 /]
[module generatePlantUML('http://www.example.org/moorestatemachine')]

[query public sanitizeName(name : String) : String =
    name.replaceAll(' ', '_')
        .replaceAll('-', '_')
        .replaceAll('\\(', '_')
        .replaceAll('\\)', '_')
        .replaceAll('[^a-zA-Z0-9_]', '')
/]

[template public generatePlantUML(aMooreStateMachine : MooreStateMachine)]
[file ('MooreStateMachine.puml', false, 'UTF-8')]

@startuml
' Auto-generated by Acceleo
' Based on the Moore State Machine model

title Moore State Machine Diagram

['['/]*[']'/] --> [aMooreStateMachine.states->select(isInitialNode = true).name.sanitizeName()/]

[for (s : State | aMooreStateMachine.states) separator('\n')]
state "[s.name/]\nOutput: [s.output.name/]" as [s.name.sanitizeName()/]
[/for]

[comment -- Generate transitions grouped by events -- /]
[for (e : Event | aMooreStateMachine.event) separator('\n\n')]
' --- Transitions for event: [e.name/] ---
[for (t : Transition | aMooreStateMachine.transition->select(event = e)) separator('\n')]
[t.source.name.sanitizeName()/] --> [t.target.name.sanitizeName()/] : [e.name/]
[/for]
[/for]

@enduml

[/file]
[/template]
```

### Moore Java Code Generation

```
[comment encoding = UTF-8 /]
[module generateJava('http://www.example.org/moorestatemachine')]

[template public generateJava(aMooreStateMachine : MooreStateMachine)]
[file ('Launcher.java', false, 'UTF-8')]
[comment -- Java class generated from a Moore State Machine model /]
/*
 * Auto-generated by Acceleo
 * Based on the Moore State Machine model.
 *
 * This code uses the jeasy-states library to build and run the FSM.
 */
package pt.ipp.isep.mescc.ramde.moore.demo;

import org.jeasy.states.api.FiniteStateMachine;
import org.jeasy.states.api.FiniteStateMachineException;
import org.jeasy.states.api.State;
import org.jeasy.states.api.Transition;
import org.jeasy.states.api.AbstractEvent;
import org.jeasy.states.core.TransitionBuilder;
import org.jeasy.states.core.FiniteStateMachineBuilder;
import org.jeasy.states.core.StateBuilder;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Launcher {

    public static void main(String... args) throws FiniteStateMachineException {

        /*
         * --- Define FSM States ---
         */
        [for (s : State | aMooreStateMachine.states) separator('\n')]
        State [s.name.replaceAll(' ', '_').replaceAll('-', '_')/] = new StateBuilder().name("[s.name/]").build();
        [/for]

        Set<State> states = new HashSet<>();
        [for (s : State | aMooreStateMachine.states) separator('\n')]
        states.add([s.name.replaceAll(' ', '_').replaceAll('-', '_')/]);
        [/for]

        /*
         * --- Define FSM Transitions ---
         */
        [for (t : Transition | aMooreStateMachine.transition) separator('\n\n')]
        Transition [t.name.replaceAll(' ', '_').replaceAll('-', '_')/] = new TransitionBuilder()
                .name("[t.name/]")
                .sourceState([t.source.name.replaceAll(' ', '_').replaceAll('-', '_')/])
                .eventType([t.event.name/]Event.class)
                .targetState([t.target.name.replaceAll(' ', '_').replaceAll('-', '_')/])
                .build();
        [/for]

        /*
         * --- Build FSM Instance ---
         */
        FiniteStateMachine fsm = new FiniteStateMachineBuilder(
            states,
            [aMooreStateMachine.states->select(isInitialNode = true).name.replaceAll(' ', '_').replaceAll('-', '_')/]
        )
        [for (t : Transition | aMooreStateMachine.transition) separator('\n')]
                .registerTransition([t.name.replaceAll(' ', '_').replaceAll('-', '_')/])
        [/for]
                .build();

        /*
         * --- Run Interactive Session ---
         */
        System.out.println("Initial state: " + fsm.getCurrentState().getName());
        Scanner scanner = new Scanner(System.in);
        System.out.println("Available events:");
        [for (e : Event | aMooreStateMachine.event) separator('\n')]
        System.out.println(" - [e.name/] ([e.name.toLowerFirst()/] key)");
        [/for]
        System.out.println("Press q to quit.");

        while (true) {
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("q")) {
                System.out.println("Bye!");
                System.exit(0);
            }

            [for (e : Event | aMooreStateMachine.event) separator('\n')]
            if (input.equalsIgnoreCase("[e.name.toLowerFirst()/]")) {
                System.out.println("Firing [e.name/] event...");
                fsm.fire(new [e.name/]Event());
                System.out.println("Current state: " + fsm.getCurrentState().getName());
            }
            [/for]
        }
    }

    /*
     * --- Generated Event Classes ---
     */
    [for (e : Event | aMooreStateMachine.event) separator('\n\n')]
    public static class [e.name/]Event extends AbstractEvent {

        public [e.name/]Event() {
            super("[e.name/]Event");
        }

        protected [e.name/]Event(String name) {
            super(name);
        }
    }
    [/for]
}
[/file]
[/template]

```

## Solution Outputs

## Mealy

Three Mealy state machine examples were modeled and generated:

* Lightswitch – models multiple brightness levels and toggling behavior.
* Turnstile – simulates entry control with coin and push events.
* Volume Control Button – implements multi-level volume adjustment and mute functionality.

Each of these models successfully generated a working Java implementation capable of simulating the defined behavior in a console environment.

Below are the generated Java classes. The [files](./files/) folder also contains the corresponding PlantUML diagrams.

### Mealy Lightswitch

```java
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
```

### Mealy Turnstile

```java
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
```

### Mealy Volume

```java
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
```

## Moore

Three Moore state machine examples were modeled and generated:

* Lightswitch – represents a light that cycles through different brightness levels when turned on and switches off completely when turned off.
* Streetlight – simulates a traffic light system that changes phases automatically based on time and can respond to pedestrian button events.
* Turnstile – models an entry control mechanism where inserting a coin unlocks the gate and pushing it locks it again.

Each of these models successfully generated a working Java implementation capable of simulating the defined behavior in a console environment.

Below are the generated Java classes. The [files](./files/) folder also contains the corresponding PlantUML diagrams.

### Moore Lightswitch

```java
/*
 * Auto-generated by Acceleo
 * Based on the Moore State Machine model.
 *
 * This code uses the jeasy-states library to build and run the FSM.
 */
package pt.ipp.isep.mescc.ramde.moore.demo;

import org.jeasy.states.api.FiniteStateMachine;
import org.jeasy.states.api.FiniteStateMachineException;
import org.jeasy.states.api.State;
import org.jeasy.states.api.Transition;
import org.jeasy.states.api.AbstractEvent;
import org.jeasy.states.core.TransitionBuilder;
import org.jeasy.states.core.FiniteStateMachineBuilder;
import org.jeasy.states.core.StateBuilder;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Launcher {

    public static void main(String... args) throws FiniteStateMachineException {

        /*
         * --- Define FSM States ---
         */
        State Light_Off = new StateBuilder().name("Light Off").build();

        State Light_On___Dimmed = new StateBuilder().name("Light On - Dimmed").build();

        State Light_On___Medium = new StateBuilder().name("Light On - Medium").build();

        State Light_On___Bright = new StateBuilder().name("Light On - Bright").build();

        Set<State> states = new HashSet<>();
        states.add(Light_Off);

        states.add(Light_On___Dimmed);

        states.add(Light_On___Medium);

        states.add(Light_On___Bright);

        /*
         * --- Define FSM Transitions ---
         */
        Transition Trans1 = new TransitionBuilder()
                .name("Trans1")
                .sourceState(Light_Off)
                .eventType(OnEventEvent.class)
                .targetState(Light_On___Dimmed)
                .build();


        Transition Trans2 = new TransitionBuilder()
                .name("Trans2")
                .sourceState(Light_On___Dimmed)
                .eventType(OffEventEvent.class)
                .targetState(Light_Off)
                .build();


        Transition Trans3 = new TransitionBuilder()
                .name("Trans3")
                .sourceState(Light_On___Dimmed)
                .eventType(OnEventEvent.class)
                .targetState(Light_On___Medium)
                .build();


        Transition Trans4 = new TransitionBuilder()
                .name("Trans4")
                .sourceState(Light_On___Medium)
                .eventType(OffEventEvent.class)
                .targetState(Light_Off)
                .build();


        Transition Trans5 = new TransitionBuilder()
                .name("Trans5")
                .sourceState(Light_On___Medium)
                .eventType(OnEventEvent.class)
                .targetState(Light_On___Bright)
                .build();


        Transition Trans6 = new TransitionBuilder()
                .name("Trans6")
                .sourceState(Light_On___Bright)
                .eventType(OffEventEvent.class)
                .targetState(Light_Off)
                .build();


        Transition Trans7 = new TransitionBuilder()
                .name("Trans7")
                .sourceState(Light_On___Bright)
                .eventType(OnEventEvent.class)
                .targetState(Light_On___Dimmed)
                .build();

        /*
         * --- Build FSM Instance ---
         */
        FiniteStateMachine fsm = new FiniteStateMachineBuilder(
            states,
            Light_Off
        )
                .registerTransition(Trans1)

                .registerTransition(Trans2)

                .registerTransition(Trans3)

                .registerTransition(Trans4)

                .registerTransition(Trans5)

                .registerTransition(Trans6)

                .registerTransition(Trans7)
                .build();

        /*
         * --- Run Interactive Session ---
         */
        System.out.println("Initial state: " + fsm.getCurrentState().getName());
        Scanner scanner = new Scanner(System.in);
        System.out.println("Available events:");
        System.out.println(" - OnEvent (onEvent key)");

        System.out.println(" - OffEvent (offEvent key)");
        System.out.println("Press q to quit.");

        while (true) {
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("q")) {
                System.out.println("Bye!");
                System.exit(0);
            }

            if (input.equalsIgnoreCase("onEvent")) {
                System.out.println("Firing OnEvent event...");
                fsm.fire(new OnEventEvent());
                System.out.println("Current state: " + fsm.getCurrentState().getName());
            }

            if (input.equalsIgnoreCase("offEvent")) {
                System.out.println("Firing OffEvent event...");
                fsm.fire(new OffEventEvent());
                System.out.println("Current state: " + fsm.getCurrentState().getName());
            }
        }
    }

    /*
     * --- Generated Event Classes ---
     */
    public static class OnEventEvent extends AbstractEvent {

        public OnEventEvent() {
            super("OnEventEvent");
        }

        protected OnEventEvent(String name) {
            super(name);
        }
    }


    public static class OffEventEvent extends AbstractEvent {

        public OffEventEvent() {
            super("OffEventEvent");
        }

        protected OffEventEvent(String name) {
            super(name);
        }
    }
}
```

### Moore Streetlight

```java
/*
 * Auto-generated by Acceleo
 * Based on the Moore State Machine model.
 *
 * This code uses the jeasy-states library to build and run the FSM.
 */
package pt.ipp.isep.mescc.ramde.moore.demo;

import org.jeasy.states.api.FiniteStateMachine;
import org.jeasy.states.api.FiniteStateMachineException;
import org.jeasy.states.api.State;
import org.jeasy.states.api.Transition;
import org.jeasy.states.api.AbstractEvent;
import org.jeasy.states.core.TransitionBuilder;
import org.jeasy.states.core.FiniteStateMachineBuilder;
import org.jeasy.states.core.StateBuilder;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Launcher {

    public static void main(String... args) throws FiniteStateMachineException {

        /*
         * --- Define FSM States ---
         */
        State State0 = new StateBuilder().name("State0").build();

        State State1 = new StateBuilder().name("State1").build();

        State State2 = new StateBuilder().name("State2").build();

        State State3 = new StateBuilder().name("State3").build();

        Set<State> states = new HashSet<>();
        states.add(State0);

        states.add(State1);

        states.add(State2);

        states.add(State3);

        /*
         * --- Define FSM Transitions ---
         */
        Transition Trans1 = new TransitionBuilder()
                .name("Trans1")
                .sourceState(State0)
                .eventType(PedestrianButtonEvent.class)
                .targetState(State1)
                .build();


        Transition Trans2 = new TransitionBuilder()
                .name("Trans2")
                .sourceState(State0)
                .eventType(TimeExpiredEvent.class)
                .targetState(State0)
                .build();


        Transition Trans3 = new TransitionBuilder()
                .name("Trans3")
                .sourceState(State1)
                .eventType(TimeExpiredEvent.class)
                .targetState(State2)
                .build();


        Transition Trans4 = new TransitionBuilder()
                .name("Trans4")
                .sourceState(State2)
                .eventType(TimeExpiredEvent.class)
                .targetState(State3)
                .build();


        Transition Trnas5 = new TransitionBuilder()
                .name("Trnas5")
                .sourceState(State3)
                .eventType(TimeExpiredEvent.class)
                .targetState(State0)
                .build();

        /*
         * --- Build FSM Instance ---
         */
        FiniteStateMachine fsm = new FiniteStateMachineBuilder(
            states,
            State0
        )
                .registerTransition(Trans1)

                .registerTransition(Trans2)

                .registerTransition(Trans3)

                .registerTransition(Trans4)

                .registerTransition(Trnas5)
                .build();

        /*
         * --- Run Interactive Session ---
         */
        System.out.println("Initial state: " + fsm.getCurrentState().getName());
        Scanner scanner = new Scanner(System.in);
        System.out.println("Available events:");
        System.out.println(" - TimeExpired (timeExpired key)");

        System.out.println(" - PedestrianButton (pedestrianButton key)");
        System.out.println("Press q to quit.");

        while (true) {
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("q")) {
                System.out.println("Bye!");
                System.exit(0);
            }

            if (input.equalsIgnoreCase("timeExpired")) {
                System.out.println("Firing TimeExpired event...");
                fsm.fire(new TimeExpiredEvent());
                System.out.println("Current state: " + fsm.getCurrentState().getName());
            }

            if (input.equalsIgnoreCase("pedestrianButton")) {
                System.out.println("Firing PedestrianButton event...");
                fsm.fire(new PedestrianButtonEvent());
                System.out.println("Current state: " + fsm.getCurrentState().getName());
            }
        }
    }

    /*
     * --- Generated Event Classes ---
     */
    public static class TimeExpiredEvent extends AbstractEvent {

        public TimeExpiredEvent() {
            super("TimeExpiredEvent");
        }

        protected TimeExpiredEvent(String name) {
            super(name);
        }
    }


    public static class PedestrianButtonEvent extends AbstractEvent {

        public PedestrianButtonEvent() {
            super("PedestrianButtonEvent");
        }

        protected PedestrianButtonEvent(String name) {
            super(name);
        }
    }
}
```

### Turnstile Moore

```java
/*
 * Auto-generated by Acceleo
 * Based on the Moore State Machine model.
 *
 * This code uses the jeasy-states library to build and run the FSM.
 */
package pt.ipp.isep.mescc.ramde.moore.demo;

import org.jeasy.states.api.FiniteStateMachine;
import org.jeasy.states.api.FiniteStateMachineException;
import org.jeasy.states.api.State;
import org.jeasy.states.api.Transition;
import org.jeasy.states.api.AbstractEvent;
import org.jeasy.states.core.TransitionBuilder;
import org.jeasy.states.core.FiniteStateMachineBuilder;
import org.jeasy.states.core.StateBuilder;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Launcher {

    public static void main(String... args) throws FiniteStateMachineException {

        /*
         * --- Define FSM States ---
         */
        State Locked = new StateBuilder().name("Locked").build();

        State Unlocked = new StateBuilder().name("Unlocked").build();

        Set<State> states = new HashSet<>();
        states.add(Locked);

        states.add(Unlocked);

        /*
         * --- Define FSM Transitions ---
         */
        Transition Unlock = new TransitionBuilder()
                .name("Unlock")
                .sourceState(Locked)
                .eventType(CoinEventEvent.class)
                .targetState(Unlocked)
                .build();


        Transition PushLocked = new TransitionBuilder()
                .name("PushLocked")
                .sourceState(Locked)
                .eventType(PushEventEvent.class)
                .targetState(Locked)
                .build();


        Transition Lock = new TransitionBuilder()
                .name("Lock")
                .sourceState(Unlocked)
                .eventType(PushEventEvent.class)
                .targetState(Locked)
                .build();


        Transition CoinUnlocked = new TransitionBuilder()
                .name("CoinUnlocked")
                .sourceState(Unlocked)
                .eventType(CoinEventEvent.class)
                .targetState(Unlocked)
                .build();

        /*
         * --- Build FSM Instance ---
         */
        FiniteStateMachine fsm = new FiniteStateMachineBuilder(
            states,
            Locked
        )
                .registerTransition(Unlock)

                .registerTransition(PushLocked)

                .registerTransition(Lock)

                .registerTransition(CoinUnlocked)
                .build();

        /*
         * --- Run Interactive Session ---
         */
        System.out.println("Initial state: " + fsm.getCurrentState().getName());
        Scanner scanner = new Scanner(System.in);
        System.out.println("Available events:");
        System.out.println(" - CoinEvent (coinEvent key)");

        System.out.println(" - PushEvent (pushEvent key)");
        System.out.println("Press q to quit.");

        while (true) {
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("q")) {
                System.out.println("Bye!");
                System.exit(0);
            }

            if (input.equalsIgnoreCase("coinEvent")) {
                System.out.println("Firing CoinEvent event...");
                fsm.fire(new CoinEventEvent());
                System.out.println("Current state: " + fsm.getCurrentState().getName());
            }

            if (input.equalsIgnoreCase("pushEvent")) {
                System.out.println("Firing PushEvent event...");
                fsm.fire(new PushEventEvent());
                System.out.println("Current state: " + fsm.getCurrentState().getName());
            }
        }
    }

    /*
     * --- Generated Event Classes ---
     */
    public static class CoinEventEvent extends AbstractEvent {

        public CoinEventEvent() {
            super("CoinEventEvent");
        }

        protected CoinEventEvent(String name) {
            super(name);
        }
    }


    public static class PushEventEvent extends AbstractEvent {

        public PushEventEvent() {
            super("PushEventEvent");
        }

        protected PushEventEvent(String name) {
            super(name);
        }
    }
}
```

## Solution Alternative(s)

An alternative approach to the problem could have been to use Xtend or Epsilon instead of Acceleo for model-to-text transformations. Xtend provides tighter integration with Java, allowing for easier debugging and a more flexible syntax, while Epsilon offers a suite of tools for model management and transformation. However, Acceleo was chosen because it follows the Model-Driven Architecture (MDA) standard by implementing MOFM2T (Model to Text Transformation Language), integrates directly with Eclipse Papyrus, and generates code with minimal configuration effort.

Another potential alternative would be to directly implement the state machines using a domain-specific language (DSL) created with tools like Xtext, allowing for a more readable syntax and custom validation rules. Yet, this would require significantly more setup time and would not directly fulfill the assignment’s requirement of leveraging Acceleo transformations.

## Alternative Implementation(s)

The same Acceleo transformation framework could be extended to generate code in other programming languages such as Python or C++.
This would demonstrate the flexibility of the approach and enable integration with different execution environments.

Additionally, the Acceleo templates could be modularized further, for example, separating state, transition, and event generation into independent templates to improve maintainability and reusability in future projects.

## Final Observations and Critical Reflection

This assignment successfully illustrated the principles of Model-Driven Engineering (MDE) and the automation of model-to-code workflows.
By leveraging Acceleo, it was possible to bridge the gap between abstract models and executable implementations with minimal manual intervention.

Key insights gained include:

* Metamodel Design Importance: The expressiveness and correctness of the generated code depend heavily on the quality and completeness of the metamodel.

* Transformation Robustness: Handling naming conventions, sanitization, and Java syntax validation required special attention during template development.

Overall, this assignment deepened the understanding of model-driven approaches, demonstrating how properly structured models can be effectively transformed into working systems.

## Member Contributions Description

### Student 1: 1220841 - Rita Barbosa

| Task                                                                                     |
|------------------------------------------------------------------------------------------|
| Assignment Tasks for Mealy State Machine                                                 |

### Student 2: 1220962 - Alfredo Ferreira

| Task                                                                                     |
|------------------------------------------------------------------------------------------|
| Assignment Tasks for Moore State Machine                                                 |
