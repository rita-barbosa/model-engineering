# RAMDE: Assignment 5 - Report

## Introduction

This report presents the work developed for Assignment 5 of the RAMDE project. The goal of this assignment is to apply Model-Based Systems Engineering (MBSE) using SysML to model both the problem and the solution of a selected system. The work includes defining requirements with EARS, building structural and behavioural diagrams, analysing safety and reliability, generating code from state machines, and creating automated tests.

The project starts with modelling the problem through mission statements, black-box/white-box views, and a Measure of Effectiveness. A requirements traceability model links elements throughout the process. The solution phase includes deriving subsystem requirements, designing a high-level architecture, modelling behaviour with state machines, and refining the MoE.

Safety and reliability are addressed by identifying hazards, analysing potential failures, and integrating mitigation measures into the models. Finally, the state machine is implemented in code and validated through automatic tests, both generated using Acceleo.

## Problem

The system to be developed in this project is a Water Distiller whose purpose is to convert contaminated water into safe, drinkable water through a simple and reliable distillation process. The problem we address is the design and specification of a distiller capable of heating water, producing steam, condensing it, and collecting purified water, while separating and removing residue generated during the process.

The distiller must operate using an external heat source. It must be able to receive dirty or untreated water, boil it to remove biological contaminants, condense the steam into purified liquid water, and discharge the remaining residue or sludge.

The design must also minimise complexity, number of parts, and operational steps, ensuring that the resulting system is simple to build, maintain, and operate. It must support varying water input conditions, allow residue removal, and ensure that the purified output meets basic safety and usability expectations.

In summary, the problem consists of modelling, specifying, and analysing a Water Distiller that performs:

* Water heating and boiling
* Steam generation and condensation
* Residue handling and discharge

## Requirements for the Assignment

This assignment requires the development of a complete SysML-based modelling project, covering both the problem and the solution of a selected system (Water Distiller). The following requirements were defined based on the assignment brief:

1. Problem Modelling Requirements

* Produce an initial set of requirements (mission statements).
* Model the system from black-box and white-box perspectives.
* Define a Measure of Effectiveness (MoE).
* Requirements traceability.

2. Solution Modelling Requirements

* Derive (sub-)system requirements from the problem analysis.
* Develop a high-level architecture using SysML structural diagrams.
* Model system behaviour using at least one state machine.
* Define a Measure of Effectiveness for the solution.
* Requirements traceability.

3. Safety and Reliability Requirements

* Identify hazards and potential system failures.
* Propose mitigation strategies.
* Integrate safety-related findings back into the models.

4. Implementation Requirements

* Generate code corresponding to the modelled state machine(s).
* Develop automatic tests to validate the implemented logic.

## Solution Design

### Model the Problem

#### Mission Statements

The mission statements are modeled as requirements and organized using a SysML Requirement Table. This view captures the key goals and scope of the system in a hierarchical tree structure, visualizing the containment relationships between objectives. This clarifies how each mission statement contributes to the overall purpose of the project.

![Mission Statements](diagrams/problem/mission-statements.png)

#### Black Box

The system context was modelled using an Internal Block Diagram to define the boundaries and interfaces of the Water Distiller. It visualizes the physical flows of DirtyH2O, Heat, and PureH2O between the system and its environment, while explicitly specifying the Operator interactions required to manage the input sources.

![System Context](diagrams/problem/system-context.png)

The signal types for water and heat flowing through the system were defined using a Block Definition Diagram. This establishes a hierarchy where DirtyH2O and PureH2O are modeled as specializations of a generic H2O, ensuring consistent data typing across the system interfaces. Additionally, H2O and Residue are defined as specializations of Fluid.

![Exchange Items](diagrams/problem/exchange-items.png)

The Use Case Diagram defines the primary interactions between the Operator and the system. It focuses strictly on the active operation phase, showing three key tasks: Operate Distiller, Tend Heat Source, and Tend Water Source. Activities like maintenance and transportation were excluded to keep the example manageable.

![Use Case](diagrams/problem/use-cases.png)

The detailed behavior of the 'Operate Distiller' use case is modeled using an Activity Diagram. Swimlanes are used to clearly separate the actions performed by the Operator from those performed by the Distiller. The flow illustrates the entire process sequence, covering system startup, the choice between manual or automatic water filling, the distillation cycle, and the final shutdown procedure.

![Activity Diagram](diagrams/problem/activity-diagram-black-box.png)

#### White Box

To detail the internal logic of the system, the high-level action Distill Water (identified in the previous 'Operate Distiller' diagram) was decomposed into a detailed Activity Diagram. This explicitly models the transformation chain, showing the continuous flow through three sequential actions: Heat Water, Boil Water, and Condense Steam.

![Decomposition Distill Water](diagrams/problem/decomposition-distill-water.png)

The system conceptual interfaces were defined using Ports typed by Interface Blocks. This specifies the nature of the physical inputs (dirty in, heat in) and outputs (purified out, sludge out), ensuring that all flows adhere to the flow properties defined.

![Conceptual Interface](diagrams/problem/conceptual-interfaces.png)

Lastly, the system's conceptual subsystems were established. The Distiller block is decomposed into three primary subsystems via Composition relationships: the Heat Exchanger (acting as the condenser), the Boiler (acting as the evaporator), and the Valve (handling drainage).

![Conceptual Subsystems](diagrams/problem/conceptual-subsystems.png)

#### Measure of Effectiveness

The system's critical success factors were formalized as Measures of Effectiveness (MOEs) within a dedicated block structure. The Water Distiller is modeled as a specialization of the MOEs Holder, inheriting attributes that quantify:

* Economic Constraints: Capital and operational costs defined in Currency[Euro].
* Performance Standards: Water purity levels defined in NTU (Nephelometric Turbidity Unit).
* Operational Feasibility: Ease of use by untrained personnel, quantified by OperatorErrorRate[%].

![MOEs](diagrams/problem/moes.png)

To ensure rigorous definition, custom Types were created to assign specific engineering units to each measure, as shown in the following diagram:

![Types](diagrams/problem/types.png)

### Model the Solution

#### (Sub-)System Requirements

The following system/subsystem requirements were derived from the previously mentioned mission statements in order to fulfill the stakeholder needs.

![Requirements](diagrams/solution/SSR.png)

#### Requirements Traceability

Tracing back the creation of system requirements to the mission statements we arrive at the following relations

![Traceability](diagrams/solution/traceability.png)

#### High Level Architecture

Here is presented the global system architecture of the water distilling system that achieves the system requirements previously mentioned, this was achieved through a block definition diagram using ports and logical interfaces to represent the flow of data/objects through the system.

![Architecture-SYS](diagrams/solution/Logical_Architecture.png)

#### Exchange Items

![Exchange-Items](diagrams/solution/Exchange-Items.png)

Taking it a step further the architecture of the 'distiller' subsystem was also modeled taking the distiller block from the global architecture as a base and expanding the inner-workings of the system using another block definition diagram.

![Distiller-Architecture](diagrams/solution/distiller-architecture.png)

#### System Behaviour Example

The behaviour of the distiller system was modeled with a state machine as follows.

![State-Machine](diagrams/solution/state-machine.png)

#### Safety and Reliability

Key safety and reliability hazards identified include overtemperature, overpressure, dry-boil, contamination bypass, residue accumulation, valve failure, leaks, and operator error.

For each hazard there could be derived additional safety requirements (e.g., low-water cutoff, redundant temperature sensors, pressure relief, accessible sludge drains, fail-safe valve positions) and proposed design mitigations (sensor redundancy, mechanical relief, thermal fuses, material selection, alarms) and procedural mitigations (operator training, preventive maintenance, sampling). The following were examples of 2 additional system requirements that could be piled on top of the already existing requirements to account for extra safety concerns.

| Req ID | Requirement (Short Description)                                     | Rationale / Purpose                               | Related Hazard              |
|--------|---------------------------------------------------------------------|---------------------------------------------------|-----------------------------|
| SR-01 | The system must verify sensor integrity before enabling the heater. | Boiler Overheating.                               | Dry-boil, Overtemperature   |
| SR-02 | The system must run a flush cycle after distillation.               | Avoiding sediment blockage due to residue buildup | Sediment Blockage           |

![Reliability](diagrams/solution/reliability.png)

## Solution Implementation

To validate the system behavior and transition from model to executable software, a Model-to-Text (M2T) transformation strategy was implemented using Acceleo. The solution utilizes a modular set of .mtl templates to automatically generate a Java-based Finite State Machine (FSM) using the Easy States library.

The entry point for the transformation is the [`generate.mtl`](project/mescc.ramde.waterdistiller/src/mescc/ramde/waterdistiller/main/generate.mtl) module. This template acts as the orchestrator, importing the subordinate modules and defining the generateElement template, which triggers the generation sequence for the State Machine elements.

The structural logic of the application is generated by [`generateMain.mtl`](project/mescc.ramde.waterdistiller/src/mescc/ramde/waterdistiller/files/generateMain.mtl). This template is responsible for:

* Constructing the FSM: It iterates through regions and vertices to instantiate State objects and builds Transition objects linking sources to targets.
* Runtime Interaction: It generates a main method containing a Scanner loop, allowing users to manually interact with the system via a Command Line Interface (CLI) by typing event names.
* Library Integration: It manages the necessary imports for the org.jeasy.states framework.

To decouple event definition from event processing, the architecture uses two distinct templates:

* Event Definitions: [`generateEvent.mtl`](project/mescc.ramde.waterdistiller/src/mescc/ramde/waterdistiller/files/generateEvent.mtl) creates specific Java classes for each Trigger defined in the model, extending the AbstractEvent class.
* Event Handlers: [`generateEventHandler.mtl`](project/mescc.ramde.waterdistiller/src/mescc/ramde/waterdistiller/files/generateEventHandler.mtl) generates the logic for responding to events. It creates classes implementing the EventHandler interface, which currently handle logging capabilities such as printing the event timestamp.

To ensure the reliability of the generated code, [`generateTestMain.mtl`](project/mescc.ramde.waterdistiller/src/mescc/ramde/waterdistiller/files/generateTestMain.mtl) produces an automated test suite. It utilizes the JUnit 5 framework to verify the state transitions:

* Setup: The `@BeforeEach` annotation is used to reconstruct the FSM topology before every test.
* Validation: Dedicated `@Test` methods simulate the firing of triggers and assert that the system transitions to the expected target state.

## Solution Alternative(s)

The selection of the Distiller design was driven by the rejection of two primary alternatives identified during the requirements analysis phase:

1. Continuous Water Transport

* Concept: Supplying remote areas via truck or air transport rather than purifying water on-site.
* Reason for Rejection: As defined in Mission Statement MS.3, the long-term logistical cost of transporting water to these remote locations was deemed prohibitive.

2. Filter-Based Purification

* Concept: Using replaceable physical filters to remove contaminants.
* Reason for Rejection: As defined in Mission Statement MS.4, this was rejected due to the limited lifecycle of viral-grade filters and the difficulty of maintaining a supply chain for replacements in the target environment.

## Alternative Implementation(s)

* For the software realization of the State Machine, a manual coding approach was considered as an alternative to the chosen Model-Driven strategy.

* Manual Implementation
  
  * Description: Writing the Java classes, Events, and Event Handlers by hand without using Acceleo templates.
  * Comparison: While manual coding offers granular control over every line of code, it increases the risk of inconsistency between the SysML model and the final software.
  * Verdict: The Model-to-Text (M2T) transformation was selected to ensure that the code (Java) remains perfectly synchronized with the architectural model (SysML), allowing for rapid regeneration if the design changes.


## Glossary

[Glossary](Glossary.md)

## Final Observations and Critical Reflection

This project demonstrated how Systems Engineering tools can organize a complex problem like building a water distiller. The process highlighted two main takeaways:

1. Code Generation Saved Time: The most valuable part of the project was using Acceleo to automatically generate Java code from the diagrams. Instead of writing the State Machine logic by hand, the model created it for us. This ensures that the code does exactly what the design says, reducing errors.

2. Clear Structure: Using SysML diagrams (like the Requirements Tree and Block Definition Diagrams) made it much easier to visualize the system. It helped us keep track of rules like "No Filters" and "Low Cost" throughout the entire design process.




## Member Contributions Description

### Student 1: 1220841 - Rita Barbosa

| Task                                                                                     |
|------------------------------------------------------------------------------------------|
| Model the Problem - Initial set of requirements                                          |
| Model the Problem - Black box and White box perspectives                                 |
| Model the Problem - Measure of Effectiveness                                             |
| Generate code for the state machine modelled in the solution                             |
| Write automatic tests for code                                                           |
| Analyze Safety and Reliability                                                           |

### Student 2: 1220962 - Alfredo Ferreira

| Task                                                   |
|--------------------------------------------------------|
| Model the Solution - (Sub-)System requirements         |
| Model the Solution - High Level architecture           |
| Model the Solution - Behaviour using one state machine |
| Model the Solution - Measure of Effectiveness          |
| Model the Problem - Requirements Traceability          |
| Model the Solution - Requirements Traceability         |
| Analyze Safety and Reliability                         |
| Glossary                                               |
