# RAMDE: Assignment 3 - Report

## Introduction

* The purpose of this assignment is to familiarize the group with **modeling languages** and the **Object Constraint Language (OCL)**.

## Problem

The assignment consists of **modeling a language**—that is, developing a **metamodel**—for the **state machines** domain.
The work is divided into **two sequential goals**:

1. **Create metamodels** for *Moore* and *Mealy* state machines.
2. **Add OCL constraints** to enforce the validity of models created from these metamodels.

## Requirements for the Assignment

### 3.1 Goal 1 — Create State Machine Metamodels

#### 3.1.1 Metamodel for *Moore* State Machines

* Explore the available editors.
* Create sample state machine models using the **Dynamic Instances** option.
* Generate and use a **modelling environment** from the `.genmodel` file to create models.

#### 3.1.2 Metamodel for *Mealy* State Machines

* Explore the available editors.
* Create sample state machine models using the **Dynamic Instances** option.
* Generate and use a **modelling environment** from the `.genmodel` file to create models.

### 3.2 Goal 2 — Add OCL Constraints

Enrich both metamodels with **OCL constraints** to prevent the creation of invalid state machine models as much as possible.

#### Example Constraints

* Names must not be empty.
* Names must have at least three characters.
* Names must start with an uppercase letter.
* Names must be unique.
* All states should be the target of at least one transition.
* There must be **exactly one** state marked as the initial state.

#### Example Constraints

* Names must not be empty

* Names must have at least 3 characters
* Names must start with an uppercase letter
* Names must be unique
* All states should be the target of at least one transition
* There must be **exactly one** state marked as the initial state

## Solution Design

The solution was divided into two independent metamodels, one for *Moore* and another for *Mealy* state machines.
Both models were implemented in Ecore, using EMF tools, and extended with OCL invariants to ensure structural and naming consistency.

## Solution Implementation

### 5.1 Moore State Machine

The metamodel for *Moore* state machines defines the key classes (`StateMachine`, `State`, `Transition`, `Event`, `Output`) and the relationships between them.
The OCL constraints ensure the uniqueness of names, the existence of a single initial state, and the validity of transitions.

```
package moorestatemachine : moorestatemachine = 'http://www.example.org/moorestatemachine'
{
 class MooreStateMachine
 {
  property states : State[2..*|1] { ordered composes };
  property transition : Transition[+|1] { ordered composes };
  property event : Event[+|1] { ordered composes };
  property output : Output[+|1] { ordered composes };
  invariant UniqueStateNames:
   self.states->isUnique(s | s.name);
  invariant UniqueTransitionNames:
   self.transition->isUnique(t | t.name);
  invariant UniqueEventNames:
   self.event->isUnique(e | e.name);
  invariant UniqueOutputNames:
   self.output->isUnique(o | o.name);
  invariant AllStatesHaveIncomingTransition:
   self.states->forAll(s |
    s.isInitialNode = true or
    self.transition->exists(t | t.target = s)
   );
  invariant SingleInitialState:
   self.states->select(s | s.isInitialNode = true)->size() = 1;
 }

 class State
 {
  property outgoing#source : Transition[*|1] { ordered };
  property incoming#target : Transition[*|1] { ordered };
  property event#states : Event[1];
  attribute name : String[?];
  attribute isInitialNode : Boolean[?];
  property output#states : Output[1];
  invariant NameNotEmpty:
   not self.name.oclIsUndefined() and self.name <> '';
  invariant NameMinLength:
   self.name.size() >= 3;
  invariant NameStartsUppercase:
   self.name.substring(1,1) = self.name.substring(1,1).toUpper();
 }

 class Transition
 {
  property source#outgoing : State[1];
  property target#incoming : State[1];
  attribute name : String[?];
  invariant NameNotEmpty:
   not self.name.oclIsUndefined() and self.name <> '';
  invariant NameMinLength:
   self.name.size() >= 3;
  invariant NameStartsUppercase:
   self.name.substring(1,1) = self.name.substring(1,1).toUpper();
  invariant ValidEndpoints:
   not self.source.oclIsUndefined() and not self.target.oclIsUndefined() and self.source <> self.target;
 }

 class Event
 {
  property states#event : State[+|1] { ordered };
  attribute name : String[?];
  invariant NameNotEmpty:
   not self.name.oclIsUndefined() and self.name <> '';
  invariant NameMinLength:
   self.name.size() >= 3;
  invariant NameStartsUppercase:
   self.name.substring(1,1) = self.name.substring(1,1).toUpper();
 }

 class Output
 {
  attribute name : String[?];
  property states#output : State[+|1] { ordered };
  invariant NameNotEmpty:
   not self.name.oclIsUndefined() and self.name <> '';
  invariant NameMinLength:
   self.name.size() >= 3;
  invariant NameStartsUppercase:
   self.name.substring(1,1) = self.name.substring(1,1).toUpper();
 }
}
```

### 5.2 Mealy State Machine

Similarly, the *Mealy* state machine metamodel includes OCL invariants to ensure consistent naming, valid connections, and proper initialization of the state machine.

```
package mealystatemachine : mealystatemachine = 'http://www.example.org/mealystatemachine'
{
 class MealyStateMachine
 {
  property states : State[2..*|1] { ordered composes };
  property transitions : Transition[+|1] { ordered composes };
  property events : Event[+|1] { ordered composes };
  property outputs : Output[+|1] { ordered composes };

  invariant UniqueStateNames:
   self.states->isUnique(name);

  invariant UniqueEventNames:
   self.events->isUnique(name);

  invariant UniqueOutputNames:
   self.outputs->isUnique(name);

  invariant UniqueTransitionNames:
   self.transitions->isUnique(name);

  invariant AllStatesReachable:
   self.states->forAll(s | self.transitions->exists(t | t.target = s));

  invariant OneInitialState:
   self.states->select(s | s.isInitialNode = true)->size() = 1;
 }

 class State
 {
  property outgoing#source : Transition[*|1] { ordered };
  property incoming#target : Transition[*|1] { ordered };
  attribute name : String[?];
  attribute isInitialNode : Boolean[?];

  invariant NameNotEmpty:
   not self.name.oclIsUndefined() and self.name.size() > 0;

  invariant NameMinLength:
   self.name.size() >= 3;

  invariant NameStartsWithUppercase:
   self.name.substring(1,1) = self.name.substring(1,1).toUpperCase();
 }

 class Transition
 {
  property event#trasnsitions : Event[1];
  property source#outgoing : State[1];
  property target#incoming : State[1];
  property output#transitions : Output[1];
  attribute name : String[?];

  invariant NameNotEmpty:
   not self.name.oclIsUndefined() and self.name.size() > 0;

  invariant NameMinLength:
   self.name.size() >= 3;

  invariant NameStartsWithUppercase:
   self.name.substring(1,1) = self.name.substring(1,1).toUpperCase();
 }

 class Event
 {
  property trasnsitions#event : Transition[+|1] { ordered };
  attribute name : String[?];

  invariant NameNotEmpty:
   not self.name.oclIsUndefined() and self.name.size() > 0;

  invariant NameMinLength:
   self.name.size() >= 3;

  invariant NameStartsWithUppercase:
   self.name.substring(1,1) = self.name.substring(1,1).toUpperCase();
 }

 class Output
 {
  property transitions#output : Transition[+|1] { ordered };
  attribute name : String[?];

  invariant NameNotEmpty:
   not self.name.oclIsUndefined() and self.name.size() > 0;

  invariant NameMinLength:
   self.name.size() >= 3;

  invariant NameStartsWithUppercase:
   self.name.substring(1,1) = self.name.substring(1,1).toUpperCase();
 }
}
```

## Solution Alternative(s)

An alternative version of the metamodel was initially developed without including the concept of Output.
In this version, only State, Transition, and Event classes were defined.
The goal was to simplify the model and focus solely on the control-flow structure.

However, this approach proved to be incomplete and semantically inaccurate, particularly when differentiating between Moore and Mealy state machines:

* There was no way to associate outputs with states or transitions.
* As a result, the behavioral distinction between Moore (output on states) and Mealy (output on transitions) could not be captured.
* The model was therefore structurally correct but behaviorally insufficient.

After identifying these limitations, the Output class was reintroduced, leading to a complete and functionally accurate representation of both types of state machines.

## Alternative Implementation(s)

No other significant implementation alternatives were explored beyond the OCL refinements and the refiment of the simplified version to the final metamodels.

## Final Observations and Critical Reflection

This assignment provided valuable hands-on experience in metamodeling and model validation through OCL.
It reinforced the importance of designing clear and expressive models that capture both structure and semantics while remaining flexible enough for later refinement.

The process of iteratively improving the metamodels (from a simpler initial design to a more complete version) illustrated how conceptual clarity evolves through experimentation and testing.

Overall, this work strengthened our understanding of model-driven engineering principles, including abstraction, constraint definition, and the relationship between metamodels and valid model instances.

## Member Contributions Description

### Student 1: 1220841 - Rita Barbosa

| Task                                                                                     |
|------------------------------------------------------------------------------------------|
| Goal 1                                                                                   |

### Student 2: 1220962 - Alfredo Ferreira

| Task                                                                                     |
|------------------------------------------------------------------------------------------|
| Goal 2                                                                                   |
