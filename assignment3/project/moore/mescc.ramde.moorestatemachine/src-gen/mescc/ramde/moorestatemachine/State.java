/**
 */
package mescc.ramde.moorestatemachine;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>State</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mescc.ramde.moorestatemachine.State#getOutgoing <em>Outgoing</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.State#getIncoming <em>Incoming</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.State#getName <em>Name</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.State#getIsInitialNode <em>Is Initial Node</em>}</li>
 *   <li>{@link mescc.ramde.moorestatemachine.State#getOutput <em>Output</em>}</li>
 * </ul>
 *
 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getState()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='NameMinLength'"
 * @generated
 */
public interface State extends EObject {
	/**
	 * Returns the value of the '<em><b>Outgoing</b></em>' reference list.
	 * The list contents are of type {@link mescc.ramde.moorestatemachine.Transition}.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.moorestatemachine.Transition#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Outgoing</em>' reference list.
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getState_Outgoing()
	 * @see mescc.ramde.moorestatemachine.Transition#getSource
	 * @model opposite="source"
	 * @generated
	 */
	EList<Transition> getOutgoing();

	/**
	 * Returns the value of the '<em><b>Incoming</b></em>' reference list.
	 * The list contents are of type {@link mescc.ramde.moorestatemachine.Transition}.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.moorestatemachine.Transition#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Incoming</em>' reference list.
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getState_Incoming()
	 * @see mescc.ramde.moorestatemachine.Transition#getTarget
	 * @model opposite="target"
	 * @generated
	 */
	EList<Transition> getIncoming();

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getState_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link mescc.ramde.moorestatemachine.State#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Is Initial Node</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Is Initial Node</em>' attribute.
	 * @see #setIsInitialNode(Boolean)
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getState_IsInitialNode()
	 * @model
	 * @generated
	 */
	Boolean getIsInitialNode();

	/**
	 * Sets the value of the '{@link mescc.ramde.moorestatemachine.State#getIsInitialNode <em>Is Initial Node</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Is Initial Node</em>' attribute.
	 * @see #getIsInitialNode()
	 * @generated
	 */
	void setIsInitialNode(Boolean value);

	/**
	 * Returns the value of the '<em><b>Output</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link mescc.ramde.moorestatemachine.Output#getStates <em>States</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Output</em>' reference.
	 * @see #setOutput(Output)
	 * @see mescc.ramde.moorestatemachine.MoorestatemachinePackage#getState_Output()
	 * @see mescc.ramde.moorestatemachine.Output#getStates
	 * @model opposite="states" required="true"
	 * @generated
	 */
	Output getOutput();

	/**
	 * Sets the value of the '{@link mescc.ramde.moorestatemachine.State#getOutput <em>Output</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Output</em>' reference.
	 * @see #getOutput()
	 * @generated
	 */
	void setOutput(Output value);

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

} // State
