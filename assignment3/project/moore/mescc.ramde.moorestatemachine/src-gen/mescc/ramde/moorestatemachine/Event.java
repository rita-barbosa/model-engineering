/**
 */
package mescc.ramde.moorestatemachine;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Event</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mescc.ramde.moorestatemachine.Event#getTransitions <em>Transitions</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.Event#getName <em>Name</em>}</li>
 * </ul>
 *
 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getEvent()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='NameMinLength'"
 * @generated
 */
public interface Event extends EObject {
	/**
	 * Returns the value of the '<em><b>Transitions</b></em>' reference list.
	 * The list contents are of type {@link mescc.ramde.moorestatemachine.Transition}.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.moorestatemachine.Transition#getEvent <em>Event</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transitions</em>' reference list.
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getEvent_Transitions()
	 * @see mescc.ramde.moorestatemachine.Transition#getEvent
	 * @model opposite="event" required="true"
	 * @generated
	 */
	EList<Transition> getTransitions();

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getEvent_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link mescc.ramde.moorestatemachine.Event#getName <em>Name</em>}' attribute.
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
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.name.substring(1,1) = self.name.substring(1,1).toUpper()'"
	 * @generated
	 */
	boolean NameStartsUppercase(DiagnosticChain diagnostics, Map<Object, Object> context);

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
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='\n\t\t\tself.name.size() &gt;= 3'"
	 * @generated
	 */
	boolean NameMinLength(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Event
