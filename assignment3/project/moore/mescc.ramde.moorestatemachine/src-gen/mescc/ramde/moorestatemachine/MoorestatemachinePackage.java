/**
 */
package mescc.ramde.moorestatemachine;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see mescc.ramde.moorestatemachine.MoorestatemachineFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface MoorestatemachinePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "moorestatemachine";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/moorestatemachine";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "moorestatemachine";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	MoorestatemachinePackage eINSTANCE = mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl.init();

	/**
	 * The meta object id for the '{@link mescc.ramde.moorestatemachine.impl.MooreStateMachineImpl <em>Moore State Machine</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mescc.ramde.moorestatemachine.impl.MooreStateMachineImpl
	 * @see mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl#getMooreStateMachine()
	 * @generated
	 */
	int MOORE_STATE_MACHINE = 0;

	/**
	 * The feature id for the '<em><b>States</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE__STATES = 0;

	/**
	 * The feature id for the '<em><b>Transition</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE__TRANSITION = 1;

	/**
	 * The feature id for the '<em><b>Event</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE__EVENT = 2;

	/**
	 * The feature id for the '<em><b>Output</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE__OUTPUT = 3;

	/**
	 * The number of structural features of the '<em>Moore State Machine</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>All States Have Incoming Transition</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE___ALL_STATES_HAVE_INCOMING_TRANSITION__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Single Initial State</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE___SINGLE_INITIAL_STATE__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Unique Transition Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE___UNIQUE_TRANSITION_NAMES__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>Unique State Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE___UNIQUE_STATE_NAMES__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The operation id for the '<em>Unique Event Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE___UNIQUE_EVENT_NAMES__DIAGNOSTICCHAIN_MAP = 4;

	/**
	 * The operation id for the '<em>Unique Output Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE___UNIQUE_OUTPUT_NAMES__DIAGNOSTICCHAIN_MAP = 5;

	/**
	 * The number of operations of the '<em>Moore State Machine</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOORE_STATE_MACHINE_OPERATION_COUNT = 6;

	/**
	 * The meta object id for the '{@link mescc.ramde.moorestatemachine.impl.StateImpl <em>State</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mescc.ramde.moorestatemachine.impl.StateImpl
	 * @see mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl#getState()
	 * @generated
	 */
	int STATE = 1;

	/**
	 * The feature id for the '<em><b>Outgoing</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE__OUTGOING = 0;

	/**
	 * The feature id for the '<em><b>Incoming</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE__INCOMING = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE__NAME = 2;

	/**
	 * The feature id for the '<em><b>Is Initial Node</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE__IS_INITIAL_NODE = 3;

	/**
	 * The feature id for the '<em><b>Output</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE__OUTPUT = 4;

	/**
	 * The number of structural features of the '<em>State</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE_FEATURE_COUNT = 5;

	/**
	 * The operation id for the '<em>Name Starts Uppercase</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE___NAME_STARTS_UPPERCASE__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Name Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Name Min Length</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>State</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE_OPERATION_COUNT = 3;

	/**
	 * The meta object id for the '{@link mescc.ramde.moorestatemachine.impl.TransitionImpl <em>Transition</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mescc.ramde.moorestatemachine.impl.TransitionImpl
	 * @see mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl#getTransition()
	 * @generated
	 */
	int TRANSITION = 2;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITION__SOURCE = 0;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITION__TARGET = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITION__NAME = 2;

	/**
	 * The feature id for the '<em><b>Event</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITION__EVENT = 3;

	/**
	 * The number of structural features of the '<em>Transition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITION_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>Name Min Length</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITION___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Name Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITION___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Valid Endpoints</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITION___VALID_ENDPOINTS__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>Name Starts Uppercase</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITION___NAME_STARTS_UPPERCASE__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The number of operations of the '<em>Transition</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSITION_OPERATION_COUNT = 4;

	/**
	 * The meta object id for the '{@link mescc.ramde.moorestatemachine.impl.EventImpl <em>Event</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mescc.ramde.moorestatemachine.impl.EventImpl
	 * @see mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl#getEvent()
	 * @generated
	 */
	int EVENT = 3;

	/**
	 * The feature id for the '<em><b>Transitions</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT__TRANSITIONS = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT__NAME = 1;

	/**
	 * The number of structural features of the '<em>Event</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Name Starts Uppercase</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT___NAME_STARTS_UPPERCASE__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Name Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Name Min Length</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>Event</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_OPERATION_COUNT = 3;

	/**
	 * The meta object id for the '{@link mescc.ramde.moorestatemachine.impl.OutputImpl <em>Output</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mescc.ramde.moorestatemachine.impl.OutputImpl
	 * @see mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl#getOutput()
	 * @generated
	 */
	int OUTPUT = 4;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTPUT__NAME = 0;

	/**
	 * The feature id for the '<em><b>States</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTPUT__STATES = 1;

	/**
	 * The number of structural features of the '<em>Output</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTPUT_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Name Starts Uppercase</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTPUT___NAME_STARTS_UPPERCASE__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Name Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTPUT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Name Min Length</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTPUT___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>Output</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTPUT_OPERATION_COUNT = 3;

	/**
	 * Returns the meta object for class '{@link mescc.ramde.moorestatemachine.MooreStateMachine <em>Moore State Machine</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Moore State Machine</em>'.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine
	 * @generated
	 */
	EClass getMooreStateMachine();

	/**
	 * Returns the meta object for the containment reference list '{@link mescc.ramde.moorestatemachine.MooreStateMachine#getStates <em>States</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>States</em>'.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine#getStates()
	 * @see #getMooreStateMachine()
	 * @generated
	 */
	EReference getMooreStateMachine_States();

	/**
	 * Returns the meta object for the containment reference list '{@link mescc.ramde.moorestatemachine.MooreStateMachine#getTransition <em>Transition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Transition</em>'.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine#getTransition()
	 * @see #getMooreStateMachine()
	 * @generated
	 */
	EReference getMooreStateMachine_Transition();

	/**
	 * Returns the meta object for the containment reference list '{@link mescc.ramde.moorestatemachine.MooreStateMachine#getEvent <em>Event</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Event</em>'.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine#getEvent()
	 * @see #getMooreStateMachine()
	 * @generated
	 */
	EReference getMooreStateMachine_Event();

	/**
	 * Returns the meta object for the containment reference list '{@link mescc.ramde.moorestatemachine.MooreStateMachine#getOutput <em>Output</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Output</em>'.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine#getOutput()
	 * @see #getMooreStateMachine()
	 * @generated
	 */
	EReference getMooreStateMachine_Output();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.MooreStateMachine#AllStatesHaveIncomingTransition(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>All States Have Incoming Transition</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>All States Have Incoming Transition</em>' operation.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine#AllStatesHaveIncomingTransition(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMooreStateMachine__AllStatesHaveIncomingTransition__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.MooreStateMachine#SingleInitialState(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Single Initial State</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Single Initial State</em>' operation.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine#SingleInitialState(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMooreStateMachine__SingleInitialState__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.MooreStateMachine#UniqueTransitionNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Transition Names</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Transition Names</em>' operation.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine#UniqueTransitionNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMooreStateMachine__UniqueTransitionNames__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.MooreStateMachine#UniqueStateNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique State Names</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique State Names</em>' operation.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine#UniqueStateNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMooreStateMachine__UniqueStateNames__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.MooreStateMachine#UniqueEventNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Event Names</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Event Names</em>' operation.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine#UniqueEventNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMooreStateMachine__UniqueEventNames__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.MooreStateMachine#UniqueOutputNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Output Names</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Output Names</em>' operation.
	 * @see mescc.ramde.moorestatemachine.MooreStateMachine#UniqueOutputNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMooreStateMachine__UniqueOutputNames__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mescc.ramde.moorestatemachine.State <em>State</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>State</em>'.
	 * @see mescc.ramde.moorestatemachine.State
	 * @generated
	 */
	EClass getState();

	/**
	 * Returns the meta object for the reference list '{@link mescc.ramde.moorestatemachine.State#getOutgoing <em>Outgoing</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Outgoing</em>'.
	 * @see mescc.ramde.moorestatemachine.State#getOutgoing()
	 * @see #getState()
	 * @generated
	 */
	EReference getState_Outgoing();

	/**
	 * Returns the meta object for the reference list '{@link mescc.ramde.moorestatemachine.State#getIncoming <em>Incoming</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Incoming</em>'.
	 * @see mescc.ramde.moorestatemachine.State#getIncoming()
	 * @see #getState()
	 * @generated
	 */
	EReference getState_Incoming();

	/**
	 * Returns the meta object for the attribute '{@link mescc.ramde.moorestatemachine.State#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see mescc.ramde.moorestatemachine.State#getName()
	 * @see #getState()
	 * @generated
	 */
	EAttribute getState_Name();

	/**
	 * Returns the meta object for the attribute '{@link mescc.ramde.moorestatemachine.State#getIsInitialNode <em>Is Initial Node</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Is Initial Node</em>'.
	 * @see mescc.ramde.moorestatemachine.State#getIsInitialNode()
	 * @see #getState()
	 * @generated
	 */
	EAttribute getState_IsInitialNode();

	/**
	 * Returns the meta object for the reference '{@link mescc.ramde.moorestatemachine.State#getOutput <em>Output</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Output</em>'.
	 * @see mescc.ramde.moorestatemachine.State#getOutput()
	 * @see #getState()
	 * @generated
	 */
	EReference getState_Output();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.State#NameStartsUppercase(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Starts Uppercase</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Starts Uppercase</em>' operation.
	 * @see mescc.ramde.moorestatemachine.State#NameStartsUppercase(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getState__NameStartsUppercase__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.State#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Not Empty</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Not Empty</em>' operation.
	 * @see mescc.ramde.moorestatemachine.State#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getState__NameNotEmpty__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.State#NameMinLength(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Min Length</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Min Length</em>' operation.
	 * @see mescc.ramde.moorestatemachine.State#NameMinLength(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getState__NameMinLength__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mescc.ramde.moorestatemachine.Transition <em>Transition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Transition</em>'.
	 * @see mescc.ramde.moorestatemachine.Transition
	 * @generated
	 */
	EClass getTransition();

	/**
	 * Returns the meta object for the reference '{@link mescc.ramde.moorestatemachine.Transition#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Source</em>'.
	 * @see mescc.ramde.moorestatemachine.Transition#getSource()
	 * @see #getTransition()
	 * @generated
	 */
	EReference getTransition_Source();

	/**
	 * Returns the meta object for the reference '{@link mescc.ramde.moorestatemachine.Transition#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see mescc.ramde.moorestatemachine.Transition#getTarget()
	 * @see #getTransition()
	 * @generated
	 */
	EReference getTransition_Target();

	/**
	 * Returns the meta object for the attribute '{@link mescc.ramde.moorestatemachine.Transition#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see mescc.ramde.moorestatemachine.Transition#getName()
	 * @see #getTransition()
	 * @generated
	 */
	EAttribute getTransition_Name();

	/**
	 * Returns the meta object for the reference '{@link mescc.ramde.moorestatemachine.Transition#getEvent <em>Event</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Event</em>'.
	 * @see mescc.ramde.moorestatemachine.Transition#getEvent()
	 * @see #getTransition()
	 * @generated
	 */
	EReference getTransition_Event();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.Transition#NameMinLength(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Min Length</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Min Length</em>' operation.
	 * @see mescc.ramde.moorestatemachine.Transition#NameMinLength(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getTransition__NameMinLength__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.Transition#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Not Empty</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Not Empty</em>' operation.
	 * @see mescc.ramde.moorestatemachine.Transition#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getTransition__NameNotEmpty__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.Transition#ValidEndpoints(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Endpoints</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Endpoints</em>' operation.
	 * @see mescc.ramde.moorestatemachine.Transition#ValidEndpoints(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getTransition__ValidEndpoints__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.Transition#NameStartsUppercase(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Starts Uppercase</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Starts Uppercase</em>' operation.
	 * @see mescc.ramde.moorestatemachine.Transition#NameStartsUppercase(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getTransition__NameStartsUppercase__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mescc.ramde.moorestatemachine.Event <em>Event</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Event</em>'.
	 * @see mescc.ramde.moorestatemachine.Event
	 * @generated
	 */
	EClass getEvent();

	/**
	 * Returns the meta object for the reference list '{@link mescc.ramde.moorestatemachine.Event#getTransitions <em>Transitions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Transitions</em>'.
	 * @see mescc.ramde.moorestatemachine.Event#getTransitions()
	 * @see #getEvent()
	 * @generated
	 */
	EReference getEvent_Transitions();

	/**
	 * Returns the meta object for the attribute '{@link mescc.ramde.moorestatemachine.Event#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see mescc.ramde.moorestatemachine.Event#getName()
	 * @see #getEvent()
	 * @generated
	 */
	EAttribute getEvent_Name();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.Event#NameStartsUppercase(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Starts Uppercase</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Starts Uppercase</em>' operation.
	 * @see mescc.ramde.moorestatemachine.Event#NameStartsUppercase(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getEvent__NameStartsUppercase__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.Event#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Not Empty</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Not Empty</em>' operation.
	 * @see mescc.ramde.moorestatemachine.Event#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getEvent__NameNotEmpty__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.Event#NameMinLength(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Min Length</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Min Length</em>' operation.
	 * @see mescc.ramde.moorestatemachine.Event#NameMinLength(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getEvent__NameMinLength__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mescc.ramde.moorestatemachine.Output <em>Output</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Output</em>'.
	 * @see mescc.ramde.moorestatemachine.Output
	 * @generated
	 */
	EClass getOutput();

	/**
	 * Returns the meta object for the attribute '{@link mescc.ramde.moorestatemachine.Output#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see mescc.ramde.moorestatemachine.Output#getName()
	 * @see #getOutput()
	 * @generated
	 */
	EAttribute getOutput_Name();

	/**
	 * Returns the meta object for the reference list '{@link mescc.ramde.moorestatemachine.Output#getStates <em>States</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>States</em>'.
	 * @see mescc.ramde.moorestatemachine.Output#getStates()
	 * @see #getOutput()
	 * @generated
	 */
	EReference getOutput_States();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.Output#NameStartsUppercase(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Starts Uppercase</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Starts Uppercase</em>' operation.
	 * @see mescc.ramde.moorestatemachine.Output#NameStartsUppercase(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getOutput__NameStartsUppercase__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.Output#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Not Empty</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Not Empty</em>' operation.
	 * @see mescc.ramde.moorestatemachine.Output#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getOutput__NameNotEmpty__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mescc.ramde.moorestatemachine.Output#NameMinLength(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Min Length</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Min Length</em>' operation.
	 * @see mescc.ramde.moorestatemachine.Output#NameMinLength(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getOutput__NameMinLength__DiagnosticChain_Map();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	MoorestatemachineFactory getMoorestatemachineFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link mescc.ramde.moorestatemachine.impl.MooreStateMachineImpl <em>Moore State Machine</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mescc.ramde.moorestatemachine.impl.MooreStateMachineImpl
		 * @see mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl#getMooreStateMachine()
		 * @generated
		 */
		EClass MOORE_STATE_MACHINE = eINSTANCE.getMooreStateMachine();

		/**
		 * The meta object literal for the '<em><b>States</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MOORE_STATE_MACHINE__STATES = eINSTANCE.getMooreStateMachine_States();

		/**
		 * The meta object literal for the '<em><b>Transition</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MOORE_STATE_MACHINE__TRANSITION = eINSTANCE.getMooreStateMachine_Transition();

		/**
		 * The meta object literal for the '<em><b>Event</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MOORE_STATE_MACHINE__EVENT = eINSTANCE.getMooreStateMachine_Event();

		/**
		 * The meta object literal for the '<em><b>Output</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MOORE_STATE_MACHINE__OUTPUT = eINSTANCE.getMooreStateMachine_Output();

		/**
		 * The meta object literal for the '<em><b>All States Have Incoming Transition</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MOORE_STATE_MACHINE___ALL_STATES_HAVE_INCOMING_TRANSITION__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getMooreStateMachine__AllStatesHaveIncomingTransition__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Single Initial State</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MOORE_STATE_MACHINE___SINGLE_INITIAL_STATE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getMooreStateMachine__SingleInitialState__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Transition Names</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MOORE_STATE_MACHINE___UNIQUE_TRANSITION_NAMES__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getMooreStateMachine__UniqueTransitionNames__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique State Names</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MOORE_STATE_MACHINE___UNIQUE_STATE_NAMES__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getMooreStateMachine__UniqueStateNames__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Event Names</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MOORE_STATE_MACHINE___UNIQUE_EVENT_NAMES__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getMooreStateMachine__UniqueEventNames__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Output Names</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MOORE_STATE_MACHINE___UNIQUE_OUTPUT_NAMES__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getMooreStateMachine__UniqueOutputNames__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mescc.ramde.moorestatemachine.impl.StateImpl <em>State</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mescc.ramde.moorestatemachine.impl.StateImpl
		 * @see mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl#getState()
		 * @generated
		 */
		EClass STATE = eINSTANCE.getState();

		/**
		 * The meta object literal for the '<em><b>Outgoing</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference STATE__OUTGOING = eINSTANCE.getState_Outgoing();

		/**
		 * The meta object literal for the '<em><b>Incoming</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference STATE__INCOMING = eINSTANCE.getState_Incoming();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATE__NAME = eINSTANCE.getState_Name();

		/**
		 * The meta object literal for the '<em><b>Is Initial Node</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATE__IS_INITIAL_NODE = eINSTANCE.getState_IsInitialNode();

		/**
		 * The meta object literal for the '<em><b>Output</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference STATE__OUTPUT = eINSTANCE.getState_Output();

		/**
		 * The meta object literal for the '<em><b>Name Starts Uppercase</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation STATE___NAME_STARTS_UPPERCASE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getState__NameStartsUppercase__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Not Empty</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation STATE___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getState__NameNotEmpty__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Min Length</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation STATE___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getState__NameMinLength__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mescc.ramde.moorestatemachine.impl.TransitionImpl <em>Transition</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mescc.ramde.moorestatemachine.impl.TransitionImpl
		 * @see mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl#getTransition()
		 * @generated
		 */
		EClass TRANSITION = eINSTANCE.getTransition();

		/**
		 * The meta object literal for the '<em><b>Source</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSITION__SOURCE = eINSTANCE.getTransition_Source();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSITION__TARGET = eINSTANCE.getTransition_Target();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRANSITION__NAME = eINSTANCE.getTransition_Name();

		/**
		 * The meta object literal for the '<em><b>Event</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSITION__EVENT = eINSTANCE.getTransition_Event();

		/**
		 * The meta object literal for the '<em><b>Name Min Length</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TRANSITION___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getTransition__NameMinLength__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Not Empty</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TRANSITION___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getTransition__NameNotEmpty__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Valid Endpoints</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TRANSITION___VALID_ENDPOINTS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getTransition__ValidEndpoints__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Starts Uppercase</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TRANSITION___NAME_STARTS_UPPERCASE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getTransition__NameStartsUppercase__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mescc.ramde.moorestatemachine.impl.EventImpl <em>Event</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mescc.ramde.moorestatemachine.impl.EventImpl
		 * @see mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl#getEvent()
		 * @generated
		 */
		EClass EVENT = eINSTANCE.getEvent();

		/**
		 * The meta object literal for the '<em><b>Transitions</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT__TRANSITIONS = eINSTANCE.getEvent_Transitions();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENT__NAME = eINSTANCE.getEvent_Name();

		/**
		 * The meta object literal for the '<em><b>Name Starts Uppercase</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation EVENT___NAME_STARTS_UPPERCASE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getEvent__NameStartsUppercase__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Not Empty</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation EVENT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getEvent__NameNotEmpty__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Min Length</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation EVENT___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getEvent__NameMinLength__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mescc.ramde.moorestatemachine.impl.OutputImpl <em>Output</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mescc.ramde.moorestatemachine.impl.OutputImpl
		 * @see mescc.ramde.moorestatemachine.impl.MoorestatemachinePackageImpl#getOutput()
		 * @generated
		 */
		EClass OUTPUT = eINSTANCE.getOutput();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OUTPUT__NAME = eINSTANCE.getOutput_Name();

		/**
		 * The meta object literal for the '<em><b>States</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference OUTPUT__STATES = eINSTANCE.getOutput_States();

		/**
		 * The meta object literal for the '<em><b>Name Starts Uppercase</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation OUTPUT___NAME_STARTS_UPPERCASE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getOutput__NameStartsUppercase__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Not Empty</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation OUTPUT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getOutput__NameNotEmpty__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Min Length</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation OUTPUT___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getOutput__NameMinLength__DiagnosticChain_Map();

	}

} //MoorestatemachinePackage
