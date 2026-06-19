/**
 */
package mescc.ramde.mealystatemachine;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Transition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mescc.ramde.mealystatemachine.Transition#getEvent <em>Event</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.Transition#getSource <em>Source</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.Transition#getTarget <em>Target</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.Transition#getOutput <em>Output</em>}</li>
 *   <li>{@link mescc.ramde.mealystatemachine.Transition#getName <em>Name</em>}</li>
 * </ul>
 *
 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getTransition()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='NameMinLength'"
 * @generated
 */
public interface Transition extends EObject {
	/**
	 * Returns the value of the '<em><b>Event</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.mealystatemachine.Event#getTrasnsitions <em>Trasnsitions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Event</em>' reference.
	 * @see #setEvent(Event)
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getTransition_Event()
	 * @see mescc.ramde.mealystatemachine.Event#getTrasnsitions
	 * @model opposite="trasnsitions" required="true"
	 * @generated
	 */
	Event getEvent();

	/**
	 * Sets the value of the '{@link mescc.ramde.mealystatemachine.Transition#getEvent <em>Event</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Event</em>' reference.
	 * @see #getEvent()
	 * @generated
	 */
	void setEvent(Event value);

	/**
	 * Returns the value of the '<em><b>Source</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.mealystatemachine.State#getOutgoing <em>Outgoing</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source</em>' reference.
	 * @see #setSource(State)
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getTransition_Source()
	 * @see mescc.ramde.mealystatemachine.State#getOutgoing
	 * @model opposite="outgoing" required="true"
	 * @generated
	 */
	State getSource();

	/**
	 * Sets the value of the '{@link mescc.ramde.mealystatemachine.Transition#getSource <em>Source</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' reference.
	 * @see #getSource()
	 * @generated
	 */
	void setSource(State value);

	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.mealystatemachine.State#getIncoming <em>Incoming</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(State)
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getTransition_Target()
	 * @see mescc.ramde.mealystatemachine.State#getIncoming
	 * @model opposite="incoming" required="true"
	 * @generated
	 */
	State getTarget();

	/**
	 * Sets the value of the '{@link mescc.ramde.mealystatemachine.Transition#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(State value);

	/**
	 * Returns the value of the '<em><b>Output</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.mealystatemachine.Output#getTransitions <em>Transitions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Output</em>' reference.
	 * @see #setOutput(Output)
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getTransition_Output()
	 * @see mescc.ramde.mealystatemachine.Output#getTransitions
	 * @model opposite="transitions" required="true"
	 * @generated
	 */
	Output getOutput();

	/**
	 * Sets the value of the '{@link mescc.ramde.mealystatemachine.Transition#getOutput <em>Output</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Output</em>' reference.
	 * @see #getOutput()
	 * @generated
	 */
	void setOutput(Output value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#getTransition_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link mescc.ramde.mealystatemachine.Transition#getName <em>Name</em>}' attribute.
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
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tnot self.name.oclIsUndefined() and self.name.size() &gt; 0'"
	 * @generated
	 */
	boolean NameNotEmpty(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.name.substring(1,1) = self.name.substring(1,1).toUpperCase()'"
	 * @generated
	 */
	boolean NameStartsWithUppercase(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.name.size() &gt;= 3'"
	 * @generated
	 */
	boolean NameMinLength(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Transition
