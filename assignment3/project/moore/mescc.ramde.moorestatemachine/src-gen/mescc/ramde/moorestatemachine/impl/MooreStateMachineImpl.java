/**
 */
package mescc.ramde.moorestatemachine.impl;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mescc.ramde.moorestatemachine.Event;
import mescc.ramde.moorestatemachine.MooreStateMachine;
import mescc.ramde.moorestatemachine.MoorestatemachinePackage;
import mescc.ramde.moorestatemachine.MoorestatemachineTables;
import mescc.ramde.moorestatemachine.Output;
import mescc.ramde.moorestatemachine.State;
import mescc.ramde.moorestatemachine.Transition;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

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
import org.eclipse.ocl.pivot.values.OrderedSetValue.Accumulator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Moore State Machine</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mescc.ramde.moorestatemachine.impl.MooreStateMachineImpl#getStates <em>States</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.impl.MooreStateMachineImpl#getTransition <em>Transition</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.impl.MooreStateMachineImpl#getEvent <em>Event</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.impl.MooreStateMachineImpl#getOutput <em>Output</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MooreStateMachineImpl extends MinimalEObjectImpl.Container implements MooreStateMachine {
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
	 * The cached value of the '{@link #getTransition() <em>Transition</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTransition()
	 * @generated
	 * @ordered
	 */
	protected EList<Transition> transition;

	/**
	 * The cached value of the '{@link #getEvent() <em>Event</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEvent()
	 * @generated
	 * @ordered
	 */
	protected EList<Event> event;

	/**
	 * The cached value of the '{@link #getOutput() <em>Output</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOutput()
	 * @generated
	 * @ordered
	 */
	protected EList<Output> output;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MooreStateMachineImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MoorestatemachinePackage.Literals.MOORE_STATE_MACHINE;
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
					MoorestatemachinePackage.MOORE_STATE_MACHINE__STATES);
		}
		return states;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Transition> getTransition() {
		if (transition == null) {
			transition = new EObjectContainmentEList<Transition>(Transition.class, this,
					MoorestatemachinePackage.MOORE_STATE_MACHINE__TRANSITION);
		}
		return transition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Event> getEvent() {
		if (event == null) {
			event = new EObjectContainmentEList<Event>(Event.class, this,
					MoorestatemachinePackage.MOORE_STATE_MACHINE__EVENT);
		}
		return event;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Output> getOutput() {
		if (output == null) {
			output = new EObjectContainmentEList<Output>(Output.class, this,
					MoorestatemachinePackage.MOORE_STATE_MACHINE__OUTPUT);
		}
		return output;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean AllStatesHaveIncomingTransition(final DiagnosticChain diagnostics,
			final Map<Object, Object> context) {
		final String constraintName = "MooreStateMachine::AllStatesHaveIncomingTransition";
		try {
			/**
			 *
			 * inv AllStatesHaveIncomingTransition:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.states->forAll(s | s.isInitialNode = true or
			 *           self.transition->exists(t | t.target = s))
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MoorestatemachinePackage.Literals.MOORE_STATE_MACHINE___ALL_STATES_HAVE_INCOMING_TRANSITION__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MoorestatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<State> states = this.getStates();
					final /*@NonInvalid*/ OrderedSetValue BOXED_states = idResolver
							.createOrderedSetOfAll(MoorestatemachineTables.ORD_CLSSid_State, states);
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
						 * s.isInitialNode = true or
						 * self.transition->exists(t | t.target = s)
						 */
						/*@Caught*/ Object CAUGHT_or;
						try {
							final /*@NonInvalid*/ Boolean isInitialNode = s.getIsInitialNode();
							final /*@NonInvalid*/ boolean eq = isInitialNode == Boolean.TRUE;
							final /*@Thrown*/ Boolean or;
							if (eq) {
								or = ValueUtil.TRUE_VALUE;
							} else {
								final /*@NonInvalid*/ List<Transition> transition = this.getTransition();
								final /*@NonInvalid*/ OrderedSetValue BOXED_transition = idResolver
										.createOrderedSetOfAll(MoorestatemachineTables.ORD_CLSSid_Transition,
												transition);
								/*@Thrown*/ Object accumulator_0 = ValueUtil.FALSE_VALUE;
								Iterator<Object> ITERATOR_t = BOXED_transition.iterator();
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
									final /*@NonInvalid*/ boolean eq_0 = target.equals(s);
									//
									if (eq_0) { // Normal successful body evaluation result
										exists = ValueUtil.TRUE_VALUE;
										break; // Stop immediately
									} else if (!eq_0) { // Normal unsuccessful body evaluation result
										; // Carry on
									} else { // Impossible badly typed result
										accumulator_0 = new InvalidValueException(PivotMessages.NonBooleanBody,
												"exists");
									}
								}
								if (exists == ValueUtil.TRUE_VALUE) {
									or = ValueUtil.TRUE_VALUE;
								} else {
									if (exists == null) {
										or = null;
									} else {
										or = ValueUtil.FALSE_VALUE;
									}
								}
							}
							CAUGHT_or = or;
						} catch (Exception e) {
							CAUGHT_or = ValueUtil.createInvalidValue(e);
						}
						//
						if (CAUGHT_or == ValueUtil.FALSE_VALUE) { // Normal unsuccessful body evaluation result
							result = ValueUtil.FALSE_VALUE;
							break; // Stop immediately
						} else if (CAUGHT_or == ValueUtil.TRUE_VALUE) { // Normal successful body evaluation result
							; // Carry on
						} else if (CAUGHT_or == null) { // Abnormal null body evaluation result
							if (accumulator == ValueUtil.TRUE_VALUE) {
								accumulator = null; // Cache a null failure
							}
						} else if (CAUGHT_or instanceof InvalidValueException) { // Abnormal exception evaluation result
							accumulator = CAUGHT_or; // Cache an exception failure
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
								(Object) null, severity_0, CAUGHT_result, MoorestatemachineTables.INT_0)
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
	public boolean SingleInitialState(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MooreStateMachine::SingleInitialState";
		try {
			/**
			 *
			 * inv SingleInitialState:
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
					MoorestatemachinePackage.Literals.MOORE_STATE_MACHINE___SINGLE_INITIAL_STATE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MoorestatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<State> states = this.getStates();
				final /*@NonInvalid*/ OrderedSetValue BOXED_states = idResolver
						.createOrderedSetOfAll(MoorestatemachineTables.ORD_CLSSid_State, states);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createOrderedSetAccumulatorValue(MoorestatemachineTables.ORD_CLSSid_State_0);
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
				final /*@NonInvalid*/ boolean result = size.equals(MoorestatemachineTables.INT_1);
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, MoorestatemachineTables.INT_0)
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
		final String constraintName = "MooreStateMachine::UniqueTransitionNames";
		try {
			/**
			 *
			 * inv UniqueTransitionNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.transition->isUnique(t | t.name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MoorestatemachinePackage.Literals.MOORE_STATE_MACHINE___UNIQUE_TRANSITION_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MoorestatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Transition> transition = this.getTransition();
					final /*@NonInvalid*/ OrderedSetValue BOXED_transition = idResolver
							.createOrderedSetOfAll(MoorestatemachineTables.ORD_CLSSid_Transition, transition);
					/*@Thrown*/ org.eclipse.ocl.pivot.values.SetValue.Accumulator accumulator = ValueUtil
							.createSetAccumulatorValue(MoorestatemachineTables.ORD_CLSSid_Transition);
					Iterator<Object> ITERATOR_t = BOXED_transition.iterator();
					/*@Thrown*/ boolean result;
					while (true) {
						if (!ITERATOR_t.hasNext()) {
							result = true;
							break;
						}
						/*@NonInvalid*/ Transition t = (Transition) ITERATOR_t.next();
						/**
						 * t.name
						 */
						final /*@NonInvalid*/ String name = t.getName();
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
								(Object) null, severity_0, CAUGHT_result, MoorestatemachineTables.INT_0)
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
	public boolean UniqueStateNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MooreStateMachine::UniqueStateNames";
		try {
			/**
			 *
			 * inv UniqueStateNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.states->isUnique(s | s.name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MoorestatemachinePackage.Literals.MOORE_STATE_MACHINE___UNIQUE_STATE_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MoorestatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<State> states = this.getStates();
					final /*@NonInvalid*/ OrderedSetValue BOXED_states = idResolver
							.createOrderedSetOfAll(MoorestatemachineTables.ORD_CLSSid_State, states);
					/*@Thrown*/ org.eclipse.ocl.pivot.values.SetValue.Accumulator accumulator = ValueUtil
							.createSetAccumulatorValue(MoorestatemachineTables.ORD_CLSSid_State);
					Iterator<Object> ITERATOR_s = BOXED_states.iterator();
					/*@Thrown*/ boolean result;
					while (true) {
						if (!ITERATOR_s.hasNext()) {
							result = true;
							break;
						}
						/*@NonInvalid*/ State s = (State) ITERATOR_s.next();
						/**
						 * s.name
						 */
						final /*@NonInvalid*/ String name = s.getName();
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
								(Object) null, severity_0, CAUGHT_result, MoorestatemachineTables.INT_0)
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
		final String constraintName = "MooreStateMachine::UniqueEventNames";
		try {
			/**
			 *
			 * inv UniqueEventNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.event->isUnique(e | e.name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MoorestatemachinePackage.Literals.MOORE_STATE_MACHINE___UNIQUE_EVENT_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MoorestatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Event> event = this.getEvent();
					final /*@NonInvalid*/ OrderedSetValue BOXED_event = idResolver
							.createOrderedSetOfAll(MoorestatemachineTables.ORD_CLSSid_Event, event);
					/*@Thrown*/ org.eclipse.ocl.pivot.values.SetValue.Accumulator accumulator = ValueUtil
							.createSetAccumulatorValue(MoorestatemachineTables.ORD_CLSSid_Event);
					Iterator<Object> ITERATOR_e_0 = BOXED_event.iterator();
					/*@Thrown*/ boolean result;
					while (true) {
						if (!ITERATOR_e_0.hasNext()) {
							result = true;
							break;
						}
						/*@NonInvalid*/ Event e_0 = (Event) ITERATOR_e_0.next();
						/**
						 * e.name
						 */
						final /*@NonInvalid*/ String name = e_0.getName();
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
								(Object) null, severity_0, CAUGHT_result, MoorestatemachineTables.INT_0)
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
		final String constraintName = "MooreStateMachine::UniqueOutputNames";
		try {
			/**
			 *
			 * inv UniqueOutputNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.output->isUnique(o | o.name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MoorestatemachinePackage.Literals.MOORE_STATE_MACHINE___UNIQUE_OUTPUT_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MoorestatemachineTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Output> output = this.getOutput();
					final /*@NonInvalid*/ OrderedSetValue BOXED_output = idResolver
							.createOrderedSetOfAll(MoorestatemachineTables.ORD_CLSSid_Output, output);
					/*@Thrown*/ org.eclipse.ocl.pivot.values.SetValue.Accumulator accumulator = ValueUtil
							.createSetAccumulatorValue(MoorestatemachineTables.ORD_CLSSid_Output);
					Iterator<Object> ITERATOR_o = BOXED_output.iterator();
					/*@Thrown*/ boolean result;
					while (true) {
						if (!ITERATOR_o.hasNext()) {
							result = true;
							break;
						}
						/*@NonInvalid*/ Output o = (Output) ITERATOR_o.next();
						/**
						 * o.name
						 */
						final /*@NonInvalid*/ String name = o.getName();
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
								(Object) null, severity_0, CAUGHT_result, MoorestatemachineTables.INT_0)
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
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__STATES:
			return ((InternalEList<?>) getStates()).basicRemove(otherEnd, msgs);
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__TRANSITION:
			return ((InternalEList<?>) getTransition()).basicRemove(otherEnd, msgs);
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__EVENT:
			return ((InternalEList<?>) getEvent()).basicRemove(otherEnd, msgs);
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__OUTPUT:
			return ((InternalEList<?>) getOutput()).basicRemove(otherEnd, msgs);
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
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__STATES:
			return getStates();
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__TRANSITION:
			return getTransition();
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__EVENT:
			return getEvent();
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__OUTPUT:
			return getOutput();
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
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__STATES:
			getStates().clear();
			getStates().addAll((Collection<? extends State>) newValue);
			return;
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__TRANSITION:
			getTransition().clear();
			getTransition().addAll((Collection<? extends Transition>) newValue);
			return;
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__EVENT:
			getEvent().clear();
			getEvent().addAll((Collection<? extends Event>) newValue);
			return;
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__OUTPUT:
			getOutput().clear();
			getOutput().addAll((Collection<? extends Output>) newValue);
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
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__STATES:
			getStates().clear();
			return;
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__TRANSITION:
			getTransition().clear();
			return;
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__EVENT:
			getEvent().clear();
			return;
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__OUTPUT:
			getOutput().clear();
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
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__STATES:
			return states != null && !states.isEmpty();
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__TRANSITION:
			return transition != null && !transition.isEmpty();
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__EVENT:
			return event != null && !event.isEmpty();
		case MoorestatemachinePackage.MOORE_STATE_MACHINE__OUTPUT:
			return output != null && !output.isEmpty();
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
		case MoorestatemachinePackage.MOORE_STATE_MACHINE___ALL_STATES_HAVE_INCOMING_TRANSITION__DIAGNOSTICCHAIN_MAP:
			return AllStatesHaveIncomingTransition((DiagnosticChain) arguments.get(0),
					(Map<Object, Object>) arguments.get(1));
		case MoorestatemachinePackage.MOORE_STATE_MACHINE___SINGLE_INITIAL_STATE__DIAGNOSTICCHAIN_MAP:
			return SingleInitialState((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MoorestatemachinePackage.MOORE_STATE_MACHINE___UNIQUE_TRANSITION_NAMES__DIAGNOSTICCHAIN_MAP:
			return UniqueTransitionNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MoorestatemachinePackage.MOORE_STATE_MACHINE___UNIQUE_STATE_NAMES__DIAGNOSTICCHAIN_MAP:
			return UniqueStateNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MoorestatemachinePackage.MOORE_STATE_MACHINE___UNIQUE_EVENT_NAMES__DIAGNOSTICCHAIN_MAP:
			return UniqueEventNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MoorestatemachinePackage.MOORE_STATE_MACHINE___UNIQUE_OUTPUT_NAMES__DIAGNOSTICCHAIN_MAP:
			return UniqueOutputNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

} //MooreStateMachineImpl
