/**
 */
package mescc.ramde.mealystatemachine.util;

import java.util.Map;

import mescc.ramde.mealystatemachine.*;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage
 * @generated
 */
public class MealystatemachineValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final MealystatemachineValidator INSTANCE = new MealystatemachineValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "mescc.ramde.mealystatemachine";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique State Names' of 'Mealy State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEALY_STATE_MACHINE__UNIQUE_STATE_NAMES = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Output Names' of 'Mealy State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEALY_STATE_MACHINE__UNIQUE_OUTPUT_NAMES = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'One Initial State' of 'Mealy State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEALY_STATE_MACHINE__ONE_INITIAL_STATE = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Transition Names' of 'Mealy State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEALY_STATE_MACHINE__UNIQUE_TRANSITION_NAMES = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Event Names' of 'Mealy State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEALY_STATE_MACHINE__UNIQUE_EVENT_NAMES = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'All States Reachable' of 'Mealy State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEALY_STATE_MACHINE__ALL_STATES_REACHABLE = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'State'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int STATE__NAME_NOT_EMPTY = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Starts With Uppercase' of 'State'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int STATE__NAME_STARTS_WITH_UPPERCASE = 8;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Min Length' of 'State'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int STATE__NAME_MIN_LENGTH = 9;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Transition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int TRANSITION__NAME_NOT_EMPTY = 10;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Starts With Uppercase' of 'Transition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int TRANSITION__NAME_STARTS_WITH_UPPERCASE = 11;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Min Length' of 'Transition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int TRANSITION__NAME_MIN_LENGTH = 12;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Event'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int EVENT__NAME_NOT_EMPTY = 13;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Starts With Uppercase' of 'Event'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int EVENT__NAME_STARTS_WITH_UPPERCASE = 14;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Min Length' of 'Event'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int EVENT__NAME_MIN_LENGTH = 15;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Output'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int OUTPUT__NAME_NOT_EMPTY = 16;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Starts With Uppercase' of 'Output'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int OUTPUT__NAME_STARTS_WITH_UPPERCASE = 17;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Min Length' of 'Output'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int OUTPUT__NAME_MIN_LENGTH = 18;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 18;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MealystatemachineValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return MealystatemachinePackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case MealystatemachinePackage.MEALY_STATE_MACHINE:
			return validateMealyStateMachine((MealyStateMachine) value, diagnostics, context);
		case MealystatemachinePackage.STATE:
			return validateState((State) value, diagnostics, context);
		case MealystatemachinePackage.TRANSITION:
			return validateTransition((Transition) value, diagnostics, context);
		case MealystatemachinePackage.EVENT:
			return validateEvent((Event) value, diagnostics, context);
		case MealystatemachinePackage.OUTPUT:
			return validateOutput((Output) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMealyStateMachine(MealyStateMachine mealyStateMachine, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(mealyStateMachine, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMealyStateMachine_UniqueOutputNames(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMealyStateMachine_OneInitialState(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMealyStateMachine_AllStatesReachable(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMealyStateMachine_UniqueTransitionNames(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMealyStateMachine_UniqueStateNames(mealyStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMealyStateMachine_UniqueEventNames(mealyStateMachine, diagnostics, context);
		return result;
	}

	/**
	 * Validates the AllStatesReachable constraint of '<em>Mealy State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMealyStateMachine_AllStatesReachable(MealyStateMachine mealyStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mealyStateMachine.AllStatesReachable(diagnostics, context);
	}

	/**
	 * Validates the UniqueStateNames constraint of '<em>Mealy State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMealyStateMachine_UniqueStateNames(MealyStateMachine mealyStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mealyStateMachine.UniqueStateNames(diagnostics, context);
	}

	/**
	 * Validates the UniqueOutputNames constraint of '<em>Mealy State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMealyStateMachine_UniqueOutputNames(MealyStateMachine mealyStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mealyStateMachine.UniqueOutputNames(diagnostics, context);
	}

	/**
	 * Validates the OneInitialState constraint of '<em>Mealy State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMealyStateMachine_OneInitialState(MealyStateMachine mealyStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mealyStateMachine.OneInitialState(diagnostics, context);
	}

	/**
	 * Validates the UniqueTransitionNames constraint of '<em>Mealy State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMealyStateMachine_UniqueTransitionNames(MealyStateMachine mealyStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mealyStateMachine.UniqueTransitionNames(diagnostics, context);
	}

	/**
	 * Validates the UniqueEventNames constraint of '<em>Mealy State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMealyStateMachine_UniqueEventNames(MealyStateMachine mealyStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mealyStateMachine.UniqueEventNames(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateState(State state, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(state, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateState_NameMinLength(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateState_NameNotEmpty(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateState_NameStartsWithUppercase(state, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NameMinLength constraint of '<em>State</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateState_NameMinLength(State state, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return state.NameMinLength(diagnostics, context);
	}

	/**
	 * Validates the NameNotEmpty constraint of '<em>State</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateState_NameNotEmpty(State state, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return state.NameNotEmpty(diagnostics, context);
	}

	/**
	 * Validates the NameStartsWithUppercase constraint of '<em>State</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateState_NameStartsWithUppercase(State state, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return state.NameStartsWithUppercase(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransition(Transition transition, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(transition, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTransition_NameMinLength(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTransition_NameNotEmpty(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTransition_NameStartsWithUppercase(transition, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NameMinLength constraint of '<em>Transition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransition_NameMinLength(Transition transition, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return transition.NameMinLength(diagnostics, context);
	}

	/**
	 * Validates the NameNotEmpty constraint of '<em>Transition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransition_NameNotEmpty(Transition transition, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return transition.NameNotEmpty(diagnostics, context);
	}

	/**
	 * Validates the NameStartsWithUppercase constraint of '<em>Transition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransition_NameStartsWithUppercase(Transition transition, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return transition.NameStartsWithUppercase(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEvent(Event event, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(event, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateEvent_NameMinLength(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateEvent_NameNotEmpty(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateEvent_NameStartsWithUppercase(event, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NameMinLength constraint of '<em>Event</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEvent_NameMinLength(Event event, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return event.NameMinLength(diagnostics, context);
	}

	/**
	 * Validates the NameNotEmpty constraint of '<em>Event</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEvent_NameNotEmpty(Event event, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return event.NameNotEmpty(diagnostics, context);
	}

	/**
	 * Validates the NameStartsWithUppercase constraint of '<em>Event</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEvent_NameStartsWithUppercase(Event event, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return event.NameStartsWithUppercase(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOutput(Output output, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(output, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateOutput_NameMinLength(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateOutput_NameNotEmpty(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateOutput_NameStartsWithUppercase(output, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NameMinLength constraint of '<em>Output</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOutput_NameMinLength(Output output, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return output.NameMinLength(diagnostics, context);
	}

	/**
	 * Validates the NameNotEmpty constraint of '<em>Output</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOutput_NameNotEmpty(Output output, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return output.NameNotEmpty(diagnostics, context);
	}

	/**
	 * Validates the NameStartsWithUppercase constraint of '<em>Output</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOutput_NameStartsWithUppercase(Output output, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return output.NameStartsWithUppercase(diagnostics, context);
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //MealystatemachineValidator
