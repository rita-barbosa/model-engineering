/**
 */
package mescc.ramde.mealystatemachine;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Mealy State Machine</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mescc.ramde.mealystatemachine.MealyStateMachine#getStates <em>States</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.MealyStateMachine#getTransitions <em>Transitions</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.MealyStateMachine#getEvents <em>Events</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.MealyStateMachine#getOutputs <em>Outputs</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.MealyStateMachine#getName <em>Name</em>}</li>
 * </ul>
 *
 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getMealyStateMachine()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='UniqueOutputNames'"
 * @generated
 */
public interface MealyStateMachine extends EObject {
	/**
	 * Returns the value of the '<em><b>States</b></em>' containment reference list.
	 * The list contents are of type {@link mescc.ramde.mealystatemachine.State}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>States</em>' containment reference list.
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getMealyStateMachine_States()
	 * @model containment="true" lower="2"
	 * @generated
	 */
	EList<State> getStates();

	/**
	 * Returns the value of the '<em><b>Transitions</b></em>' containment reference list.
	 * The list contents are of type {@link mescc.ramde.mealystatemachine.Transition}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transitions</em>' containment reference list.
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getMealyStateMachine_Transitions()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Transition> getTransitions();

	/**
	 * Returns the value of the '<em><b>Events</b></em>' containment reference list.
	 * The list contents are of type {@link mescc.ramde.mealystatemachine.Event}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Events</em>' containment reference list.
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getMealyStateMachine_Events()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Event> getEvents();

	/**
	 * Returns the value of the '<em><b>Outputs</b></em>' containment reference list.
	 * The list contents are of type {@link mescc.ramde.mealystatemachine.Output}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Outputs</em>' containment reference list.
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getMealyStateMachine_Outputs()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Output> getOutputs();

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getMealyStateMachine_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link mescc.ramde.mealystatemachine.MealyStateMachine#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.states-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean UniqueStateNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.outputs-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean UniqueOutputNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.states-&gt;select(s | s.isInitialNode = true)-&gt;size() = 1'"
	 * @generated
	 */
	boolean OneInitialState(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.transitions-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean UniqueTransitionNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.events-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean UniqueEventNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.states-&gt;forAll(s | self.transitions-&gt;exists(t | t.target = s))'"
	 * @generated
	 */
	boolean AllStatesReachable(DiagnosticChain diagnostics, Map<Object, Object> context);

} // MealyStateMachine
