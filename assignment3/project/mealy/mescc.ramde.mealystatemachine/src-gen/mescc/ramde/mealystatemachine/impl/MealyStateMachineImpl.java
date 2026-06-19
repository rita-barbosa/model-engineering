/**
 */
package mescc.ramde.mealystatemachine.impl;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mescc.ramde.mealystatemachine.Event;
import mescc.ramde.mealystatemachine.MealyStateMachine;
import mescc.ramde.mealystatemachine.MealystatemachinePackage;
import mescc.ramde.mealystatemachine.MealystatemachineTables;
import mescc.ramde.mealystatemachine.Output;
import mescc.ramde.mealystatemachine.State;
import mescc.ramde.mealystatemachine.Transition;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;
import org.eclipse.ocl.pivot.evaluation.Executor;
import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.library.collection.CollectionSizeOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.messages.PivotMessages;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;
import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Mealy State Machine</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mescc.ramde.mealystatemachine.impl.MealyStateMachineImpl#getStates <em>States</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.impl.MealyStateMachineImpl#getTransitions <em>Transitions</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.impl.MealyStateMachineImpl#getEvents <em>Events</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.impl.MealyStateMachineImpl#getOutputs <em>Outputs</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.impl.MealyStateMachineImpl#getName <em>Name</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MealyStateMachineImpl extends MinimalEObjectImpl.Container implements MealyStateMachine {
	/**
	 * The cached value of the '{@link #getStates() <em>States</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStates()
	 * @generated
	 * @ordered
	 */
	protected EList<State> states;

	/**
	 * The cached value of the '{@link #getTransitions() <em>Transitions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTransitions()
	 * @generated
	 * @ordered
	 */
	protected EList<Transition> transitions;

	/**
	 * The cached value of the '{@link #getEvents() <em>Events</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEvents()
	 * @generated
	 * @ordered
	 */
	protected EList<Event> events;

	/**
	 * The cached value of the '{@link #getOutputs() <em>Outputs</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOutputs()
	 * @generated
	 * @ordered
	 */
	protected EList<Output> outputs;

	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MealyStateMachineImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MealystatemachinePackage.Literals.MEALY_STATE_MACHINE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<State> getStates() {
		if (states == null) {
			states = new EObjectContainmentEList<State>(State.class, this,
					MealystatemachinePackage.MEALY_STATE_MACHINE__STATES);
		}
		return states;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Transition> getTransitions() {
		if (transitions == null) {
			transitions = new EObjectContainmentEList<Transition>(Transition.class, this,
					MealystatemachinePackage.MEALY_STATE_MACHINE__TRANSITIONS);
		}
		return transitions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Event> getEvents() {
		if (events == null) {
			events = new EObjectContainmentEList<Event>(Event.class, this,
					MealystatemachinePackage.MEALY_STATE_MACHINE__EVENTS);
		}
		return events;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Output> getOutputs() {
		if (outputs == null) {
			outputs = new EObjectContainmentEList<Output>(Output.class, this,
					MealystatemachinePackage.MEALY_STATE_MACHINE__OUTPUTS);
		}
		return outputs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MealystatemachinePackage.MEALY_STATE_MACHINE__NAME,
					oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueStateNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MealyStateMachine::UniqueStateNames";
		try {
			/**
			 *
			 * inv UniqueStateNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.states->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealystatemachinePackage.Literals.MEALY_STATE_MACHINE___UNIQUE_STATE_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealystatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<State> states = this.getStates();
					final /*@NonInvalid*/ OrderedSetValue BOXED_states = idResolver
							.createOrderedSetOfAll(MealystatemachineTables.ORD_CLSSid_State, states);
					/*@Thrown*/ Accumulator accumulator = ValueUtil
							.createSetAccumulatorValue(MealystatemachineTables.ORD_CLSSid_State);
					Iterator<Object> ITERATOR__1 = BOXED_states.iterator();
					/*@Thrown*/ boolean result;
					while (true) {
						if (!ITERATOR__1.hasNext()) {
							result = true;
							break;
						}
						/*@NonInvalid*/ State _1 = (State) ITERATOR__1.next();
						/**
						 * name
						 */
						final /*@NonInvalid*/ String name = _1.getName();
						//
						if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
							result = false;
							break; // Abort after second find
						} else {
							accumulator.add(name);
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, MealystatemachineTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueOutputNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MealyStateMachine::UniqueOutputNames";
		try {
			/**
			 *
			 * inv UniqueOutputNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.outputs->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealystatemachinePackage.Literals.MEALY_STATE_MACHINE___UNIQUE_OUTPUT_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealystatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Output> outputs = this.getOutputs();
					final /*@NonInvalid*/ OrderedSetValue BOXED_outputs = idResolver
							.createOrderedSetOfAll(MealystatemachineTables.ORD_CLSSid_Output, outputs);
					/*@Thrown*/ Accumulator accumulator = ValueUtil
							.createSetAccumulatorValue(MealystatemachineTables.ORD_CLSSid_Output);
					Iterator<Object> ITERATOR__1 = BOXED_outputs.iterator();
					/*@Thrown*/ boolean result;
					while (true) {
						if (!ITERATOR__1.hasNext()) {
							result = true;
							break;
						}
						/*@NonInvalid*/ Output _1 = (Output) ITERATOR__1.next();
						/**
						 * name
						 */
						final /*@NonInvalid*/ String name = _1.getName();
						//
						if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
							result = false;
							break; // Abort after second find
						} else {
							accumulator.add(name);
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, MealystatemachineTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean OneInitialState(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MealyStateMachine::OneInitialState";
		try {
			/**
			 *
			 * inv OneInitialState:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[1] = self.states->select(s | s.isInitialNode = true)
			 *         ->size() = 1
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealystatemachinePackage.Literals.MEALY_STATE_MACHINE___ONE_INITIAL_STATE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealystatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<State> states = this.getStates();
				final /*@NonInvalid*/ OrderedSetValue BOXED_states = idResolver
						.createOrderedSetOfAll(MealystatemachineTables.ORD_CLSSid_State, states);
				/*@Thrown*/ org.eclipse.ocl.pivot.values.OrderedSetValue.Accumulator accumulator = ValueUtil
						.createOrderedSetAccumulatorValue(MealystatemachineTables.ORD_CLSSid_State_0);
				Iterator<Object> ITERATOR_s = BOXED_states.iterator();
				/*@NonInvalid*/ OrderedSetValue select;
				while (true) {
					if (!ITERATOR_s.hasNext()) {
						select = accumulator;
						break;
					}
					/*@NonInvalid*/ State s = (State) ITERATOR_s.next();
					/**
					 * s.isInitialNode = true
					 */
					final /*@NonInvalid*/ Boolean isInitialNode = s.getIsInitialNode();
					final /*@NonInvalid*/ boolean eq = isInitialNode == Boolean.TRUE;
					//
					if (eq) {
						accumulator.add(s);
					}
				}
				final /*@NonInvalid*/ IntegerValue size = CollectionSizeOperation.INSTANCE.evaluate(select);
				final /*@NonInvalid*/ boolean result = size.equals(MealystatemachineTables.INT_1);
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, MealystatemachineTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueTransitionNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MealyStateMachine::UniqueTransitionNames";
		try {
			/**
			 *
			 * inv UniqueTransitionNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.transitions->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealystatemachinePackage.Literals.MEALY_STATE_MACHINE___UNIQUE_TRANSITION_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealystatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Transition> transitions = this.getTransitions();
					final /*@NonInvalid*/ OrderedSetValue BOXED_transitions = idResolver
							.createOrderedSetOfAll(MealystatemachineTables.ORD_CLSSid_Transition, transitions);
					/*@Thrown*/ Accumulator accumulator = ValueUtil
							.createSetAccumulatorValue(MealystatemachineTables.ORD_CLSSid_Transition);
					Iterator<Object> ITERATOR__1 = BOXED_transitions.iterator();
					/*@Thrown*/ boolean result;
					while (true) {
						if (!ITERATOR__1.hasNext()) {
							result = true;
							break;
						}
						/*@NonInvalid*/ Transition _1 = (Transition) ITERATOR__1.next();
						/**
						 * name
						 */
						final /*@NonInvalid*/ String name = _1.getName();
						//
						if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
							result = false;
							break; // Abort after second find
						} else {
							accumulator.add(name);
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, MealystatemachineTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueEventNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MealyStateMachine::UniqueEventNames";
		try {
			/**
			 *
			 * inv UniqueEventNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.events->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealystatemachinePackage.Literals.MEALY_STATE_MACHINE___UNIQUE_EVENT_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealystatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Event> events = this.getEvents();
					final /*@NonInvalid*/ OrderedSetValue BOXED_events = idResolver
							.createOrderedSetOfAll(MealystatemachineTables.ORD_CLSSid_Event, events);
					/*@Thrown*/ Accumulator accumulator = ValueUtil
							.createSetAccumulatorValue(MealystatemachineTables.ORD_CLSSid_Event);
					Iterator<Object> ITERATOR__1 = BOXED_events.iterator();
					/*@Thrown*/ boolean result;
					while (true) {
						if (!ITERATOR__1.hasNext()) {
							result = true;
							break;
						}
						/*@NonInvalid*/ Event _1 = (Event) ITERATOR__1.next();
						/**
						 * name
						 */
						final /*@NonInvalid*/ String name = _1.getName();
						//
						if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
							result = false;
							break; // Abort after second find
						} else {
							accumulator.add(name);
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, MealystatemachineTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean AllStatesReachable(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MealyStateMachine::AllStatesReachable";
		try {
			/**
			 *
			 * inv AllStatesReachable:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.states->forAll(s |
			 *           self.transitions->exists(t | t.target = s))
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealystatemachinePackage.Literals.MEALY_STATE_MACHINE___ALL_STATES_REACHABLE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealystatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<State> states = this.getStates();
					final /*@NonInvalid*/ OrderedSetValue BOXED_states = idResolver
							.createOrderedSetOfAll(MealystatemachineTables.ORD_CLSSid_State, states);
					/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
					Iterator<Object> ITERATOR_s = BOXED_states.iterator();
					/*@Thrown*/ Boolean result;
					while (true) {
						if (!ITERATOR_s.hasNext()) {
							if (accumulator == null) {
								result = null;
							} else if (accumulator == ValueUtil.TRUE_VALUE) {
								result = ValueUtil.TRUE_VALUE;
							} else {
								throw (InvalidValueException) accumulator;
							}
							break;
						}
						/*@NonInvalid*/ State s = (State) ITERATOR_s.next();
						/**
						 * self.transitions->exists(t | t.target = s)
						 */
						final /*@NonInvalid*/ List<Transition> transitions = this.getTransitions();
						final /*@NonInvalid*/ OrderedSetValue BOXED_transitions = idResolver
								.createOrderedSetOfAll(MealystatemachineTables.ORD_CLSSid_Transition, transitions);
						/*@Thrown*/ Object accumulator_0 = ValueUtil.FALSE_VALUE;
						Iterator<Object> ITERATOR_t = BOXED_transitions.iterator();
						/*@NonInvalid*/ Boolean exists;
						while (true) {
							if (!ITERATOR_t.hasNext()) {
								if (accumulator_0 == ValueUtil.FALSE_VALUE) {
									exists = ValueUtil.FALSE_VALUE;
								} else {
									throw (InvalidValueException) accumulator_0;
								}
								break;
							}
							/*@NonInvalid*/ Transition t = (Transition) ITERATOR_t.next();
							/**
							 * t.target = s
							 */
							final /*@NonInvalid*/ State target = t.getTarget();
							final /*@NonInvalid*/ boolean eq = target.equals(s);
							//
							if (eq) { // Normal successful body evaluation result
								exists = ValueUtil.TRUE_VALUE;
								break; // Stop immediately
							} else if (!eq) { // Normal unsuccessful body evaluation result
								; // Carry on
							} else { // Impossible badly typed result
								accumulator_0 = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
							}
						}
						//
						if (exists == ValueUtil.FALSE_VALUE) { // Normal unsuccessful body evaluation result
							result = ValueUtil.FALSE_VALUE;
							break; // Stop immediately
						} else if (exists == ValueUtil.TRUE_VALUE) { // Normal successful body evaluation result
							; // Carry on
						} else if (exists == null) { // Abnormal null body evaluation result
							if (accumulator == ValueUtil.TRUE_VALUE) {
								accumulator = null; // Cache a null failure
							}
						} else { // Impossible badly typed result
							accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, MealystatemachineTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case MealystatemachinePackage.MEALY_STATE_MACHINE__STATES:
			return ((InternalEList<?>) getStates()).basicRemove(otherEnd, msgs);
		case MealystatemachinePackage.MEALY_STATE_MACHINE__TRANSITIONS:
			return ((InternalEList<?>) getTransitions()).basicRemove(otherEnd, msgs);
		case MealystatemachinePackage.MEALY_STATE_MACHINE__EVENTS:
			return ((InternalEList<?>) getEvents()).basicRemove(otherEnd, msgs);
		case MealystatemachinePackage.MEALY_STATE_MACHINE__OUTPUTS:
			return ((InternalEList<?>) getOutputs()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case MealystatemachinePackage.MEALY_STATE_MACHINE__STATES:
			return getStates();
		case MealystatemachinePackage.MEALY_STATE_MACHINE__TRANSITIONS:
			return getTransitions();
		case MealystatemachinePackage.MEALY_STATE_MACHINE__EVENTS:
			return getEvents();
		case MealystatemachinePackage.MEALY_STATE_MACHINE__OUTPUTS:
			return getOutputs();
		case MealystatemachinePackage.MEALY_STATE_MACHINE__NAME:
			return getName();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case MealystatemachinePackage.MEALY_STATE_MACHINE__STATES:
			getStates().clear();
			getStates().addAll((Collection<? extends State>) newValue);
			return;
		case MealystatemachinePackage.MEALY_STATE_MACHINE__TRANSITIONS:
			getTransitions().clear();
			getTransitions().addAll((Collection<? extends Transition>) newValue);
			return;
		case MealystatemachinePackage.MEALY_STATE_MACHINE__EVENTS:
			getEvents().clear();
			getEvents().addAll((Collection<? extends Event>) newValue);
			return;
		case MealystatemachinePackage.MEALY_STATE_MACHINE__OUTPUTS:
			getOutputs().clear();
			getOutputs().addAll((Collection<? extends Output>) newValue);
			return;
		case MealystatemachinePackage.MEALY_STATE_MACHINE__NAME:
			setName((String) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case MealystatemachinePackage.MEALY_STATE_MACHINE__STATES:
			getStates().clear();
			return;
		case MealystatemachinePackage.MEALY_STATE_MACHINE__TRANSITIONS:
			getTransitions().clear();
			return;
		case MealystatemachinePackage.MEALY_STATE_MACHINE__EVENTS:
			getEvents().clear();
			return;
		case MealystatemachinePackage.MEALY_STATE_MACHINE__OUTPUTS:
			getOutputs().clear();
			return;
		case MealystatemachinePackage.MEALY_STATE_MACHINE__NAME:
			setName(NAME_EDEFAULT);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case MealystatemachinePackage.MEALY_STATE_MACHINE__STATES:
			return states != null && !states.isEmpty();
		case MealystatemachinePackage.MEALY_STATE_MACHINE__TRANSITIONS:
			return transitions != null && !transitions.isEmpty();
		case MealystatemachinePackage.MEALY_STATE_MACHINE__EVENTS:
			return events != null && !events.isEmpty();
		case MealystatemachinePackage.MEALY_STATE_MACHINE__OUTPUTS:
			return outputs != null && !outputs.isEmpty();
		case MealystatemachinePackage.MEALY_STATE_MACHINE__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
		case MealystatemachinePackage.MEALY_STATE_MACHINE___ONE_INITIAL_STATE__DIAGNOSTICCHAIN_MAP:
			return OneInitialState((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MealystatemachinePackage.MEALY_STATE_MACHINE___ALL_STATES_REACHABLE__DIAGNOSTICCHAIN_MAP:
			return AllStatesReachable((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MealystatemachinePackage.MEALY_STATE_MACHINE___UNIQUE_TRANSITION_NAMES__DIAGNOSTICCHAIN_MAP:
			return UniqueTransitionNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MealystatemachinePackage.MEALY_STATE_MACHINE___UNIQUE_STATE_NAMES__DIAGNOSTICCHAIN_MAP:
			return UniqueStateNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MealystatemachinePackage.MEALY_STATE_MACHINE___UNIQUE_EVENT_NAMES__DIAGNOSTICCHAIN_MAP:
			return UniqueEventNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MealystatemachinePackage.MEALY_STATE_MACHINE___UNIQUE_OUTPUT_NAMES__DIAGNOSTICCHAIN_MAP:
			return UniqueOutputNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(')');
		return result.toString();
	}

} //MealyStateMachineImpl
