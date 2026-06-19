/**
 */
package mescc.ramde.moorestatemachine;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Moore State Machine</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mescc.ramde.moorestatemachine.MooreStateMachine#getStates <em>States</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.MooreStateMachine#getTransition <em>Transition</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.MooreStateMachine#getEvent <em>Event</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.MooreStateMachine#getOutput <em>Output</em>}</li>
 * </ul>
 *
 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getMooreStateMachine()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='UniqueOutputNames'"
 * @generated
 */
public interface MooreStateMachine extends EObject {
	/**
	 * Returns the value of the '<em><b>States</b></em>' containment reference list.
	 * The list contents are of type {@link mescc.ramde.moorestatemachine.State}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>States</em>' containment reference list.
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getMooreStateMachine_States()
	 * @model containment="true" lower="2"
	 * @generated
	 */
	EList<State> getStates();

	/**
	 * Returns the value of the '<em><b>Transition</b></em>' containment reference list.
	 * The list contents are of type {@link mescc.ramde.moorestatemachine.Transition}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transition</em>' containment reference list.
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getMooreStateMachine_Transition()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Transition> getTransition();

	/**
	 * Returns the value of the '<em><b>Event</b></em>' containment reference list.
	 * The list contents are of type {@link mescc.ramde.moorestatemachine.Event}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Event</em>' containment reference list.
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getMooreStateMachine_Event()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Event> getEvent();

	/**
	 * Returns the value of the '<em><b>Output</b></em>' containment reference list.
	 * The list contents are of type {@link mescc.ramde.moorestatemachine.Output}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Output</em>' containment reference list.
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getMooreStateMachine_Output()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Output> getOutput();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.states-&gt;forAll(s |\n\t\t\t\ts.isInitialNode = true or\n\t\t\t\tself.transition-&gt;exists(t | t.target = s)\n\t\t\t)'"
	 * @generated
	 */
	boolean AllStatesHaveIncomingTransition(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.states-&gt;select(s | s.isInitialNode = true)-&gt;size() = 1'"
	 * @generated
	 */
	boolean SingleInitialState(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.transition-&gt;isUnique(t | t.name)'"
	 * @generated
	 */
	boolean UniqueTransitionNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.states-&gt;isUnique(s | s.name)'"
	 * @generated
	 */
	boolean UniqueStateNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.event-&gt;isUnique(e | e.name)'"
	 * @generated
	 */
	boolean UniqueEventNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.output-&gt;isUnique(o | o.name)'"
	 * @generated
	 */
	boolean UniqueOutputNames(DiagnosticChain diagnostics, Map<Object, Object> context);

} // MooreStateMachine
