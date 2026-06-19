/**
 */
package mescc.ramde.moorestatemachine.util;

import java.util.Map;

import mescc.ramde.moorestatemachine.*;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage
 * @generated
 */
public class MoorestatemachineValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final MoorestatemachineValidator INSTANCE = new MoorestatemachineValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "mescc.ramde.moorestatemachine";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'All States Have Incoming Transition' of 'Moore State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MOORE_STATE_MACHINE__ALL_STATES_HAVE_INCOMING_TRANSITION = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Single Initial State' of 'Moore State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MOORE_STATE_MACHINE__SINGLE_INITIAL_STATE = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Transition Names' of 'Moore State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MOORE_STATE_MACHINE__UNIQUE_TRANSITION_NAMES = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique State Names' of 'Moore State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MOORE_STATE_MACHINE__UNIQUE_STATE_NAMES = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Event Names' of 'Moore State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MOORE_STATE_MACHINE__UNIQUE_EVENT_NAMES = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Output Names' of 'Moore State Machine'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MOORE_STATE_MACHINE__UNIQUE_OUTPUT_NAMES = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Starts Uppercase' of 'State'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int STATE__NAME_STARTS_UPPERCASE = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'State'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int STATE__NAME_NOT_EMPTY = 8;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Min Length' of 'State'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int STATE__NAME_MIN_LENGTH = 9;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Min Length' of 'Transition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int TRANSITION__NAME_MIN_LENGTH = 10;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Transition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int TRANSITION__NAME_NOT_EMPTY = 11;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Endpoints' of 'Transition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int TRANSITION__VALID_ENDPOINTS = 12;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Starts Uppercase' of 'Transition'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int TRANSITION__NAME_STARTS_UPPERCASE = 13;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Starts Uppercase' of 'Event'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int EVENT__NAME_STARTS_UPPERCASE = 14;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Event'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int EVENT__NAME_NOT_EMPTY = 15;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Min Length' of 'Event'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int EVENT__NAME_MIN_LENGTH = 16;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Starts Uppercase' of 'Output'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int OUTPUT__NAME_STARTS_UPPERCASE = 17;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Output'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int OUTPUT__NAME_NOT_EMPTY = 18;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Min Length' of 'Output'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int OUTPUT__NAME_MIN_LENGTH = 19;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 19;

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
	public MoorestatemachineValidator() {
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
		return MoorestatemachinePackage.eINSTANCE;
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
		case MoorestatemachinePackage.MOORE_STATE_MACHINE:
			return validateMooreStateMachine((MooreStateMachine) value, diagnostics, context);
		case MoorestatemachinePackage.STATE:
			return validateState((State) value, diagnostics, context);
		case MoorestatemachinePackage.TRANSITION:
			return validateTransition((Transition) value, diagnostics, context);
		case MoorestatemachinePackage.EVENT:
			return validateEvent((Event) value, diagnostics, context);
		case MoorestatemachinePackage.OUTPUT:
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
	public boolean validateMooreStateMachine(MooreStateMachine mooreStateMachine, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(mooreStateMachine, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMooreStateMachine_UniqueOutputNames(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMooreStateMachine_AllStatesHaveIncomingTransition(mooreStateMachine, diagnostics,
					context);
		if (result || diagnostics != null)
			result &= validateMooreStateMachine_SingleInitialState(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMooreStateMachine_UniqueTransitionNames(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMooreStateMachine_UniqueStateNames(mooreStateMachine, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMooreStateMachine_UniqueEventNames(mooreStateMachine, diagnostics, context);
		return result;
	}

	/**
	 * Validates the UniqueStateNames constraint of '<em>Moore State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMooreStateMachine_UniqueStateNames(MooreStateMachine mooreStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mooreStateMachine.UniqueStateNames(diagnostics, context);
	}

	/**
	 * Validates the UniqueTransitionNames constraint of '<em>Moore State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMooreStateMachine_UniqueTransitionNames(MooreStateMachine mooreStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mooreStateMachine.UniqueTransitionNames(diagnostics, context);
	}

	/**
	 * Validates the UniqueEventNames constraint of '<em>Moore State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMooreStateMachine_UniqueEventNames(MooreStateMachine mooreStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mooreStateMachine.UniqueEventNames(diagnostics, context);
	}

	/**
	 * Validates the UniqueOutputNames constraint of '<em>Moore State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMooreStateMachine_UniqueOutputNames(MooreStateMachine mooreStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mooreStateMachine.UniqueOutputNames(diagnostics, context);
	}

	/**
	 * Validates the AllStatesHaveIncomingTransition constraint of '<em>Moore State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMooreStateMachine_AllStatesHaveIncomingTransition(MooreStateMachine mooreStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mooreStateMachine.AllStatesHaveIncomingTransition(diagnostics, context);
	}

	/**
	 * Validates the SingleInitialState constraint of '<em>Moore State Machine</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMooreStateMachine_SingleInitialState(MooreStateMachine mooreStateMachine,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return mooreStateMachine.SingleInitialState(diagnostics, context);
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
			result &= validateState_NameStartsUppercase(state, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateState_NameNotEmpty(state, diagnostics, context);
		return result;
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
	 * Validates the NameMinLength constraint of '<em>State</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateState_NameMinLength(State state, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return state.NameMinLength(diagnostics, context);
	}

	/**
	 * Validates the NameStartsUppercase constraint of '<em>State</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateState_NameStartsUppercase(State state, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return state.NameStartsUppercase(diagnostics, context);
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
			result &= validateTransition_NameStartsUppercase(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTransition_NameMinLength(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTransition_NameNotEmpty(transition, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTransition_ValidEndpoints(transition, diagnostics, context);
		return result;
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
	 * Validates the NameStartsUppercase constraint of '<em>Transition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransition_NameStartsUppercase(Transition transition, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return transition.NameStartsUppercase(diagnostics, context);
	}

	/**
	 * Validates the ValidEndpoints constraint of '<em>Transition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransition_ValidEndpoints(Transition transition, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return transition.ValidEndpoints(diagnostics, context);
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
			result &= validateEvent_NameStartsUppercase(event, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateEvent_NameNotEmpty(event, diagnostics, context);
		return result;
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
	 * Validates the NameMinLength constraint of '<em>Event</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEvent_NameMinLength(Event event, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return event.NameMinLength(diagnostics, context);
	}

	/**
	 * Validates the NameStartsUppercase constraint of '<em>Event</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateEvent_NameStartsUppercase(Event event, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return event.NameStartsUppercase(diagnostics, context);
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
			result &= validateOutput_NameStartsUppercase(output, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateOutput_NameNotEmpty(output, diagnostics, context);
		return result;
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
	 * Validates the NameStartsUppercase constraint of '<em>Output</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOutput_NameStartsUppercase(Output output, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return output.NameStartsUppercase(diagnostics, context);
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

} //MoorestatemachineValidator
