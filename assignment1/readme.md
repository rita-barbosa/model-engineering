# RAMDE: Assignment 1 - Report

## Introduction

For this assignment, the team was tasked with the following objectives:

1. Evaluate the project regarding design and coding best practices.

2. Verify whether the project supports Mealy State Machines. If not, extend the project to support them.

3. Verify whether the project supports Moore State Machines. If not, extend the project to support them.

4. Implement a light switch state machine for both Moore and Mealy machines, as described in the project specification.

5. Analyze the existing unit tests and add new ones where necessary to improve coverage.

6. Document all work in this README file, following the provided template.

## Problem

### Design and Coding Best Practices

The project demonstrates a generally consistent application of object-oriented principles. The SOLID design principles are applied in most areas, as nearly all objects are defined with attributes represented either as raw types or abstractions. The main exception lies in the `State` class, which does not implement an interface. As a result, its use as an attribute in other classes requires a direct reference to the concrete implementation, conflicting with the dependency inversion principle. To address this issue (and to update the `State` class for additional reasons), the implementation will be revised.

### Mealy State Machine Support

The base project already supports Mealy state machines. These machines produce outputs whenever a state transition is triggered. In the provided implementation, this behavior is handled by the eventHandler attribute in the TransitionImpl class.

```java
final class TransitionImpl<E extends Event> implements Transition {

    private String name;
    private State sourceState;
    private State targetState;
    private Class<E> eventType;
    private EventHandler<E> eventHandler;

    public TransitionImpl() {
        name = Utils.DEFAULT_TRANSITION_NAME;
    }
    ...
```

### Moore State Machine Support

The initial implementation does not support Moore machines, as the `State` class does not allow defining or producing outputs upon state entry. Therefore, an update to the implementation is needed in order to enable support for Moore State Machine.

### Lightswitch Example

After making sure that the implementation supports Moore and Mealy machine, a lightswitch example will be implemented according to the following diagrams.

* **Moore**

![Lightswitch Example - Moore](imageAssets/lightswitch-example-moore.png)

* **Mealy**

![Lightswitch Example - Mealy](imageAssets/lightswitch-example-mealy.png)

### Unit Tests

The existing unit tests covered core functionality but lacked tests for certain edge cases and behaviors. Since class implementations must be modified, several unit tests need to be redesigned, and new ones need to be added to improve overall coverage.

## Requirements for the Assignment

The assignment required:

* Refactoring the State class to align with good OOP practices.
* Extending the project to support Moore state machines.
* Implementing Mealy and Moore State Machine for a lightswitch example.
* Implementing new unit tests to ensure correctness and increase coverage.

## Solution Design

![Class Diagram](imageAssets/CD.svg)

### Moore Support

To extend the project with Moore machine support, a design approach consistent with the existing Mealy implementation was adopted. Specifically:

* A new State interface was defined, ensuring proper abstraction and compliance with the Dependency Inversion Principle (SOLID).

* A concrete implementation (`StateImpl`) was developed, mirroring the separation between `Transition` and `TransitionImpl` already present in the project.

* A dedicated builder class was introduced (`StateBuilder`), applying the Builder Pattern to simplify the creation of states. This approach provides flexibility, as the builder can be configured to include either state-based outputs (for Moore machines) or transition-based outputs (for Mealy machines), allowing the implementation to support both models as required.

* The `fire()` method in `FiniteStateMachineImpl` was updated to support both Mealy and Moore semantics. Depending on the type of machine being used, it executes the corresponding behavior: for Mealy machines, it triggers the event handler defined in the transition; for Moore machines, it executes the entry action defined in the target state. This selective handling ensures the correct execution model while maintaining a unified implementation.

This design choice ensures architectural consistency, supports extensibility, and maintains adherence to object-oriented best practices. It also promotes flexibility by decoupling state definitions from their construction, making the project easier to maintain and evolve.

### Lightswitch Example

For the Light Switch state machine, the implementation follows a structure similar to the Turnstile example provided in the base project.

* Two event classes (`OnEvent` and `OffEvent`) were created to model user interactions as depicted in the design diagrams.

* A `Brightness` event handler was implemented to react to these events, adjusting the system’s behavior accordingly.

* Separate classes were created for the Moore and Mealy versions of the state machine, encapsulating their specific execution logic.

The key difference lies in the handling of outputs:

* In a Moore machine, outputs are associated with states, and thus states were designed to carry event handlers.

* In a Mealy machine, outputs are associated with transitions, which already had support for event handlers in the existing architecture.

This design guarantees that both machine types remain consistent with the project and its applied design patterns.

## Solution Implementation

### Moore Support

#### `State` Interface

```java
public interface State  {
    String getName();
    EventHandler getEventHandler();
}
```

#### `State` Implementation

```java
final class StateImpl<E extends Event> implements State {

    private String name;
    private EventHandler<E> eventHandler;

    public StateImpl() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EventHandler<? extends Event> getEventHandler() {
        return eventHandler;
    }

    public void setEventHandler(EventHandler<E> eventHandler) {
        this.eventHandler = eventHandler;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        StateImpl that = (StateImpl) o;

        return name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
```

#### `State` Builder

```java
public class StateBuilder {

    private final StateImpl state;

    public StateBuilder() {
        state = new StateImpl();
    }

    public StateBuilder name(final String name) {
        state.setName(name);
        return this;
    }

    public <E extends Event> StateBuilder eventHandler(final EventHandler<E> eventHandler) {
        state.setEventHandler(eventHandler);
        return this;
    }

    public State build() {
        return state;
    }

}
```

#### `FiniteStateMachineImpl.java` Implementation

```java
final class FiniteStateMachineImpl implements FiniteStateMachine {

    ...

    @Override
    @SuppressWarnings("unchecked")
    public final synchronized State fire(final Event event) throws FiniteStateMachineException {

        if (!finalStates.isEmpty() && finalStates.contains(currentState)) {
            LOGGER.log(Level.WARNING,
                    "FSM is in final state '" + currentState.getName() + "', event " + event + " is ignored.");
            return currentState;
        }

        if (event == null) {
            LOGGER.log(Level.WARNING, "Null event fired, FSM state unchanged");
            return currentState;
        }

        for (Transition transition : transitions) {
            if (currentState.equals(transition.getSourceState()) &&
                    transition.getEventType().equals(event.getClass()) &&
                    states.contains(transition.getTargetState())) {
                try {
                    if (transition.getEventHandler() != null) {
                        transition.getEventHandler().handleEvent(event);
                    }

                    State targetState = transition.getTargetState();
                    currentState = targetState;

                    if (currentState instanceof StateImpl) {
                        EventHandler<Event> entryHandler = (EventHandler<Event>) ((StateImpl<?>) currentState)
                                .getEventHandler();
                        if (entryHandler != null) {
                            entryHandler.handleEvent(event);
                        }
                    }

                    lastEvent = event;
                    lastTransition = transition;

                    break;
                } catch (Exception e) {
                    LOGGER.log(Level.SEVERE,
                            "Exception during handling event " + event + " of transition " + transition, e);
                    throw new FiniteStateMachineException(transition, event, e);
                }
            }

        }
        return currentState;
    }

    ...
}

```

### Lightswitch Example

#### Moore

```java
public class MooreLightSwitch {
 
    public static void main(String[] args) throws FiniteStateMachineException {

        State lightOff = new StateBuilder()
                .name("Light Off")
                .entryAction(new Brightness("Off"))
                .build();

        State lightDimmed = new StateBuilder()
                .name("Light On - Dimmed")
                .entryAction(new Brightness("Low"))
                .build();

        State lightMedium = new StateBuilder()
                .name("Light On - Medium")
                .entryAction(new Brightness("Medium"))
                .build();

        State lightBright = new StateBuilder()
                .name("Light On - Bright")
                .entryAction(new Brightness("High"))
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
```

#### Mealy

```java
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
```

#### Common Implementation

* **`OnEvent.java`**

```java
class OnEvent extends AbstractEvent {

    public OnEvent() {
        super("OnEvent");
    }

    protected OnEvent(String name) {
        super(name);
    }
}
```

* **`OffEvent.java`**

```java
class OffEvent extends AbstractEvent {

    public OffEvent() {
        super("OffEvent");
    }

    protected OffEvent(String name) {
        super(name);
    }
}
```

* **`Brightness.java`**

```java
public class Brightness implements EventHandler<AbstractEvent> {
    private final String brightness;

    public Brightness(String brightness) {
        this.brightness = brightness;
    }

    public void handleEvent(AbstractEvent event) {
        System.out.println(
                "Notified about event '" + event.getName() + "' triggered at " + new Date(event.getTimestamp()));
        System.out.println("Light brightness set to: " + brightness);
    }
}

```

## Solution Alternative(s)

An alternative design explored the possibility of creating two separate classes, one dedicated to Mealy machines and another to Moore machines. While this approach would have provided a clear separation of concerns, it was ultimately rejected as unnecessarily complex and because it would have required significant modifications to the existing Transition class. Instead, the chosen solution focused on extending the current architecture with minimal disruption.

![Alternative CD](imageAssets/CD-Alternative.svg)

Another option considered was to simply extend the original State implementation by adding an event handler attribute and providing overloaded constructors (one with the attribute and one without). However, this solution was discarded as it does not align with good design practices: it introduces rigidity, undermines the use of the Builder Pattern, and goes against the project’s established approach.

## Alternative Implementation(s)

The alternative solution was presented only at a conceptual level. The unified solution was deemed more maintainable, extensible, and consistent with the project’s existing architecture.

## Tests

## [BrightnessTest](easy-states-master/src/test/java/org/jeasy/states/core/BrightnessTest.java)

This test verifies that the **`Brightness` event handler** reacts correctly to events:

* It sets up a temporary output stream to capture `System.out` messages.
* When a `TestEvent` (extending `AbstractEvent`) is fired, the handler prints:
  * Event details (`Notified about event ...`)
  * The configured brightness level (`Light brightness set to: HIGH`).
* Assertions confirm that both messages appear in the output.

This ensures that event handling logic in the `Brightness` class produces the expected side effects (console output).

## [TestRegisterTransitionEvents](easy-states-master/src/test/java/org/jeasy/states/core/FiniteStateMachineBuilderTest.java)

This test ensures that a **finite state machine builder** correctly registers multiple transitions:

* Two states (`s1`, `s2`) are created with `StateBuilder`.
* Two transitions are defined:
  * `t1`: from `s1` → `s2`, triggered by `DummyEvent`, handled by `handler1`.
  * `t2`: from `s2` → `s1`, triggered by `AnotherDummyEvent`, handled by `handler2`.
* A `FiniteStateMachine` is built with these states and transitions.
* The test asserts that both transitions are present in the FSM after registration.

This verifies that transition registration via `FiniteStateMachineBuilder` works as expected.

## [TransitionImplTest](easy-states-master/src/test/java/org/jeasy/states/core/TransitionImplTest.java)

This test class verifies the correctness of `TransitionImpl` in multiple scenarios:

* **Equality & HashCode**
  * Transitions with the same source state and triggering event are equal and share the same hash code.
  * Transitions with different source states or event types are not equal.
  * A transition is equal to itself but never equal to `null` or a different type.

* **Default Values**
  * If no name is set, the transition uses `Utils.DEFAULT_TRANSITION_NAME`.

* **Setters and Getters**
  * Name, source state, target state, event type, and event handler are properly stored and retrieved.

* **String Representation**
  * `toString()` includes all relevant transition information (name, states, event type, handler).

This ensures that `TransitionImpl` behaves consistently as a value object and exposes its metadata correctly.

## [StateImplTest](easy-states-master/src/test/java/org/jeasy/states/core/StateImplTest.java)

This test suite verifies the behavior of the `StateImpl` class, including basic property management, equality, and the execution of entry/exit actions.

#### Basic getters/setters

* **`testNameGetterAndSetter`**: Confirms that the state name can be set and retrieved correctly.
* **`testEntryActionAssignment`**: Verifies that the entry action can be assigned and retrieved.
* **`testExitActionAssignment`**: Verifies that the exit action can be assigned and retrieved.

#### Equality & hashCode

* **`testEqualsAndHashCode_sameName`**: Ensures that two states with the same name are considered equal and have the same hash code.
* **`testEqualsAndHashCode_differentName`**: Ensures that two states with different names are not equal and have different hash codes.
* **`testEquals_self`**: Confirms that a state is equal to itself.
* **`testEquals_nullOrOtherType`**: Ensures that a state is not equal to `null` or an object of a different type.

#### Entry/Exit action invocation

* **`testEntryActionExecution`**: Simulates firing the entry action and verifies that the handler is executed.
* **`testExitActionExecution`**: Simulates firing the exit action and verifies that the handler is executed.

This suite ensures that `StateImpl` behaves correctly as a data holder for state name and actions, and that its equality semantics are based on the state name.

# Final Observations and Critical Reflection

The base project was well-structured and adhered to OOP best practices, with the notable exception of the State class. Refactoring resolved this issue while enabling Moore machine support.

The unit test suite was strengthened by covering missing behaviors, particularly in StateImpl and TransitionImpl. Overall, the project now supports both Mealy and Moore finite state machines with improved test coverage and design quality.

## Member Contributions Description

### Student 1: 1220841 - Rita Barbosa

| Task                                                                                     |
|------------------------------------------------------------------------------------------|
| Evaluate the project regarding design and coding best practices                          |
| Analyze the unit tests of the project and, if necessary, add more tests to improve coverage |
| Evaluate if the project supports Moore State Machines; update if necessary               |
| Implement Light Switch example                                        |

### Student 2: 1220962 - Alfredo Ferreira

| Task                                                                                     |
|------------------------------------------------------------------------------------------|
| Evaluate the project regarding design and coding best practices                          |
| Analyze the unit tests of the project and, if necessary, add more tests to improve coverage |
| Evaluate if the project supports Mealy State Machines; update if necessary               |
| Implement Light Switch example                                         |
