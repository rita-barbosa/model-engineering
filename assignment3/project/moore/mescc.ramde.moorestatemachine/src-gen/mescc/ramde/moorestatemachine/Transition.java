/**
 */
package mescc.ramde.moorestatemachine;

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
 *   <li>{@link mescc.ramde.moorestatemachine.Transition#getSource <em>Source</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.Transition#getTarget <em>Target</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.Transition#getName <em>Name</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.Transition#getEvent <em>Event</em>}</li>
 * </ul>
 *
 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getTransition()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='NameStartsUppercase'"
 * @generated
 */
public interface Transition extends EObject {
	/**
	 * Returns the value of the '<em><b>Source</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.moorestatemachine.State#getOutgoing <em>Outgoing</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source</em>' reference.
	 * @see #setSource(State)
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getTransition_Source()
	 * @see mescc.ramde.moorestatemachine.State#getOutgoing
	 * @model opposite="outgoing" required="true"
	 * @generated
	 */
	State getSource();

	/**
	 * Sets the value of the '{@link mescc.ramde.moorestatemachine.Transition#getSource <em>Source</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' reference.
	 * @see #getSource()
	 * @generated
	 */
	void setSource(State value);

	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.moorestatemachine.State#getIncoming <em>Incoming</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(State)
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getTransition_Target()
	 * @see mescc.ramde.moorestatemachine.State#getIncoming
	 * @model opposite="incoming" required="true"
	 * @generated
	 */
	State getTarget();

	/**
	 * Sets the value of the '{@link mescc.ramde.moorestatemachine.Transition#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(State value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getTransition_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link mescc.ramde.moorestatemachine.Transition#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Event</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.moorestatemachine.Event#getTransitions <em>Transitions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Event</em>' reference.
	 * @see #setEvent(Event)
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getTransition_Event()
	 * @see mescc.ramde.moorestatemachine.Event#getTransitions
	 * @model opposite="transitions"
	 * @generated
	 */
	Event getEvent();

	/**
	 * Sets the value of the '{@link mescc.ramde.moorestatemachine.Transition#getEvent <em>Event</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Event</em>' reference.
	 * @see #getEvent()
	 * @generated
	 */
	void setEvent(Event value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.name.size() &gt;= 3'"
	 * @generated
	 */
	boolean NameMinLength(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tnot self.name.oclIsUndefined() and self.name &lt;&gt; \'\''"
	 * @generated
	 */
	boolean NameNotEmpty(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tnot self.source.oclIsUndefined() and not self.target.oclIsUndefined() and self.source &lt;&gt; self.target'"
	 * @generated
	 */
	boolean ValidEndpoints(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.name.substring(1,1) = self.name.substring(1,1).toUpper()'"
	 * @generated
	 */
	boolean NameStartsUppercase(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Transition
