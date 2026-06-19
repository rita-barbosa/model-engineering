/**
 */
package mescc.ramde.mealystatemachine.impl;

import mescc.ramde.mealystatemachine.Event;
import mescc.ramde.mealystatemachine.MealyStateMachine;
import mescc.ramde.mealystatemachine.MealystatemachineFactory;
import mescc.ramde.mealystatemachine.MealystatemachinePackage;
import mescc.ramde.mealystatemachine.Output;
import mescc.ramde.mealystatemachine.State;
import mescc.ramde.mealystatemachine.Transition;

import mescc.ramde.mealystatemachine.util.MealystatemachineValidator;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class MealystatemachinePackageImpl extends EPackageImpl implements MealystatemachinePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass mealyStateMachineEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass stateEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass transitionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass eventEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass outputEClass = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see mescc.ramde.mealystatemachine.MealystatemachinePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private MealystatemachinePackageImpl() {
		super(eNS_URI, MealystatemachineFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link MealystatemachinePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static MealystatemachinePackage init() {
		if (isInited)
			return (MealystatemachinePackage) EPackage.Registry.INSTANCE.getEPackage(MealystatemachinePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredMealystatemachinePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		MealystatemachinePackageImpl theMealystatemachinePackage = registeredMealystatemachinePackage instanceof MealystatemachinePackageImpl
				? (MealystatemachinePackageImpl) registeredMealystatemachinePackage
				: new MealystatemachinePackageImpl();

		isInited = true;

		// Create package meta-data objects
		theMealystatemachinePackage.createPackageContents();

		// Initialize created meta-data
		theMealystatemachinePackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(theMealystatemachinePackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return MealystatemachineValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		theMealystatemachinePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(MealystatemachinePackage.eNS_URI, theMealystatemachinePackage);
		return theMealystatemachinePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMealyStateMachine() {
		return mealyStateMachineEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMealyStateMachine_States() {
		return (EReference) mealyStateMachineEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMealyStateMachine_Transitions() {
		return (EReference) mealyStateMachineEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMealyStateMachine_Events() {
		return (EReference) mealyStateMachineEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMealyStateMachine_Outputs() {
		return (EReference) mealyStateMachineEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMealyStateMachine_Name() {
		return (EAttribute) mealyStateMachineEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMealyStateMachine__UniqueStateNames__DiagnosticChain_Map() {
		return mealyStateMachineEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMealyStateMachine__UniqueOutputNames__DiagnosticChain_Map() {
		return mealyStateMachineEClass.getEOperations().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMealyStateMachine__OneInitialState__DiagnosticChain_Map() {
		return mealyStateMachineEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMealyStateMachine__UniqueTransitionNames__DiagnosticChain_Map() {
		return mealyStateMachineEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMealyStateMachine__UniqueEventNames__DiagnosticChain_Map() {
		return mealyStateMachineEClass.getEOperations().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMealyStateMachine__AllStatesReachable__DiagnosticChain_Map() {
		return mealyStateMachineEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getState() {
		return stateEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getState_Outgoing() {
		return (EReference) stateEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getState_Incoming() {
		return (EReference) stateEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getState_Name() {
		return (EAttribute) stateEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getState_IsInitialNode() {
		return (EAttribute) stateEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getState__NameNotEmpty__DiagnosticChain_Map() {
		return stateEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getState__NameStartsWithUppercase__DiagnosticChain_Map() {
		return stateEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getState__NameMinLength__DiagnosticChain_Map() {
		return stateEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTransition() {
		return transitionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTransition_Event() {
		return (EReference) transitionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTransition_Source() {
		return (EReference) transitionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTransition_Target() {
		return (EReference) transitionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTransition_Output() {
		return (EReference) transitionEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTransition_Name() {
		return (EAttribute) transitionEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getTransition__NameNotEmpty__DiagnosticChain_Map() {
		return transitionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getTransition__NameStartsWithUppercase__DiagnosticChain_Map() {
		return transitionEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getTransition__NameMinLength__DiagnosticChain_Map() {
		return transitionEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEvent() {
		return eventEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getEvent_Trasnsitions() {
		return (EReference) eventEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEvent_Name() {
		return (EAttribute) eventEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getEvent__NameNotEmpty__DiagnosticChain_Map() {
		return eventEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getEvent__NameStartsWithUppercase__DiagnosticChain_Map() {
		return eventEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getEvent__NameMinLength__DiagnosticChain_Map() {
		return eventEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getOutput() {
		return outputEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getOutput_Transitions() {
		return (EReference) outputEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getOutput_Name() {
		return (EAttribute) outputEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getOutput__NameNotEmpty__DiagnosticChain_Map() {
		return outputEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getOutput__NameStartsWithUppercase__DiagnosticChain_Map() {
		return outputEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getOutput__NameMinLength__DiagnosticChain_Map() {
		return outputEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MealystatemachineFactory getMealystatemachineFactory() {
		return (MealystatemachineFactory) getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		mealyStateMachineEClass = createEClass(MEALY_STATE_MACHINE);
		createEReference(mealyStateMachineEClass, MEALY_STATE_MACHINE__STATES);
		createEReference(mealyStateMachineEClass, MEALY_STATE_MACHINE__TRANSITIONS);
		createEReference(mealyStateMachineEClass, MEALY_STATE_MACHINE__EVENTS);
		createEReference(mealyStateMachineEClass, MEALY_STATE_MACHINE__OUTPUTS);
		createEAttribute(mealyStateMachineEClass, MEALY_STATE_MACHINE__NAME);
		createEOperation(mealyStateMachineEClass, MEALY_STATE_MACHINE___ONE_INITIAL_STATE__DIAGNOSTICCHAIN_MAP);
		createEOperation(mealyStateMachineEClass, MEALY_STATE_MACHINE___ALL_STATES_REACHABLE__DIAGNOSTICCHAIN_MAP);
		createEOperation(mealyStateMachineEClass, MEALY_STATE_MACHINE___UNIQUE_TRANSITION_NAMES__DIAGNOSTICCHAIN_MAP);
		createEOperation(mealyStateMachineEClass, MEALY_STATE_MACHINE___UNIQUE_STATE_NAMES__DIAGNOSTICCHAIN_MAP);
		createEOperation(mealyStateMachineEClass, MEALY_STATE_MACHINE___UNIQUE_EVENT_NAMES__DIAGNOSTICCHAIN_MAP);
		createEOperation(mealyStateMachineEClass, MEALY_STATE_MACHINE___UNIQUE_OUTPUT_NAMES__DIAGNOSTICCHAIN_MAP);

		stateEClass = createEClass(STATE);
		createEReference(stateEClass, STATE__OUTGOING);
		createEReference(stateEClass, STATE__INCOMING);
		createEAttribute(stateEClass, STATE__NAME);
		createEAttribute(stateEClass, STATE__IS_INITIAL_NODE);
		createEOperation(stateEClass, STATE___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);
		createEOperation(stateEClass, STATE___NAME_STARTS_WITH_UPPERCASE__DIAGNOSTICCHAIN_MAP);
		createEOperation(stateEClass, STATE___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP);

		transitionEClass = createEClass(TRANSITION);
		createEReference(transitionEClass, TRANSITION__EVENT);
		createEReference(transitionEClass, TRANSITION__SOURCE);
		createEReference(transitionEClass, TRANSITION__TARGET);
		createEReference(transitionEClass, TRANSITION__OUTPUT);
		createEAttribute(transitionEClass, TRANSITION__NAME);
		createEOperation(transitionEClass, TRANSITION___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);
		createEOperation(transitionEClass, TRANSITION___NAME_STARTS_WITH_UPPERCASE__DIAGNOSTICCHAIN_MAP);
		createEOperation(transitionEClass, TRANSITION___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP);

		eventEClass = createEClass(EVENT);
		createEReference(eventEClass, EVENT__TRASNSITIONS);
		createEAttribute(eventEClass, EVENT__NAME);
		createEOperation(eventEClass, EVENT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);
		createEOperation(eventEClass, EVENT___NAME_STARTS_WITH_UPPERCASE__DIAGNOSTICCHAIN_MAP);
		createEOperation(eventEClass, EVENT___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP);

		outputEClass = createEClass(OUTPUT);
		createEReference(outputEClass, OUTPUT__TRANSITIONS);
		createEAttribute(outputEClass, OUTPUT__NAME);
		createEOperation(outputEClass, OUTPUT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);
		createEOperation(outputEClass, OUTPUT___NAME_STARTS_WITH_UPPERCASE__DIAGNOSTICCHAIN_MAP);
		createEOperation(outputEClass, OUTPUT___NAME_MIN_LENGTH__DIAGNOSTICCHAIN_MAP);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized)
			return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes

		// Initialize classes, features, and operations; add parameters
		initEClass(mealyStateMachineEClass, MealyStateMachine.class, "MealyStateMachine", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getMealyStateMachine_States(), this.getState(), null, "states", null, 2, -1,
				MealyStateMachine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMealyStateMachine_Transitions(), this.getTransition(), null, "transitions", null, 1, -1,
				MealyStateMachine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMealyStateMachine_Events(), this.getEvent(), null, "events", null, 1, -1,
				MealyStateMachine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMealyStateMachine_Outputs(), this.getOutput(), null, "outputs", null, 1, -1,
				MealyStateMachine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMealyStateMachine_Name(), ecorePackage.getEString(), "name", null, 0, 1,
				MealyStateMachine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getMealyStateMachine__OneInitialState__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "OneInitialState", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMealyStateMachine__AllStatesReachable__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"AllStatesReachable", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMealyStateMachine__UniqueTransitionNames__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "UniqueTransitionNames", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMealyStateMachine__UniqueStateNames__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"UniqueStateNames", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMealyStateMachine__UniqueEventNames__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"UniqueEventNames", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMealyStateMachine__UniqueOutputNames__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"UniqueOutputNames", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(stateEClass, State.class, "State", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getState_Outgoing(), this.getTransition(), this.getTransition_Source(), "outgoing", null, 0, -1,
				State.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getState_Incoming(), this.getTransition(), this.getTransition_Target(), "incoming", null, 0, -1,
				State.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getState_Name(), ecorePackage.getEString(), "name", null, 0, 1, State.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getState_IsInitialNode(), ecorePackage.getEBooleanObject(), "isInitialNode", null, 0, 1,
				State.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);

		op = initEOperation(getState__NameNotEmpty__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NameNotEmpty",
				0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getState__NameStartsWithUppercase__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NameStartsWithUppercase", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getState__NameMinLength__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NameMinLength",
				0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(transitionEClass, Transition.class, "Transition", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getTransition_Event(), this.getEvent(), this.getEvent_Trasnsitions(), "event", null, 1, 1,
				Transition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTransition_Source(), this.getState(), this.getState_Outgoing(), "source", null, 1, 1,
				Transition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTransition_Target(), this.getState(), this.getState_Incoming(), "target", null, 1, 1,
				Transition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTransition_Output(), this.getOutput(), this.getOutput_Transitions(), "output", null, 1, 1,
				Transition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTransition_Name(), ecorePackage.getEString(), "name", null, 0, 1, Transition.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getTransition__NameNotEmpty__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NameNotEmpty", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getTransition__NameStartsWithUppercase__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NameStartsWithUppercase", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getTransition__NameMinLength__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NameMinLength", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(eventEClass, Event.class, "Event", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getEvent_Trasnsitions(), this.getTransition(), this.getTransition_Event(), "trasnsitions", null,
				1, -1, Event.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEvent_Name(), ecorePackage.getEString(), "name", null, 0, 1, Event.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getEvent__NameNotEmpty__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NameNotEmpty",
				0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getEvent__NameStartsWithUppercase__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NameStartsWithUppercase", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getEvent__NameMinLength__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NameMinLength",
				0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(outputEClass, Output.class, "Output", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getOutput_Transitions(), this.getTransition(), this.getTransition_Output(), "transitions", null,
				1, -1, Output.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getOutput_Name(), ecorePackage.getEString(), "name", null, 0, 1, Output.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getOutput__NameNotEmpty__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NameNotEmpty",
				0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getOutput__NameStartsWithUppercase__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NameStartsWithUppercase", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getOutput__NameMinLength__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NameMinLength", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot
		createPivotAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation(this, source, new String[] {});
		addAnnotation(mealyStateMachineEClass, source, new String[] { "constraints", "UniqueOutputNames" });
		addAnnotation(stateEClass, source, new String[] { "constraints", "NameMinLength" });
		addAnnotation(transitionEClass, source, new String[] { "constraints", "NameMinLength" });
		addAnnotation(eventEClass, source, new String[] { "constraints", "NameMinLength" });
		addAnnotation(outputEClass, source, new String[] { "constraints", "NameMinLength" });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation(getMealyStateMachine__OneInitialState__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.states->select(s | s.isInitialNode = true)->size() = 1" });
		addAnnotation(getMealyStateMachine__AllStatesReachable__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.states->forAll(s | self.transitions->exists(t | t.target = s))" });
		addAnnotation(getMealyStateMachine__UniqueTransitionNames__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.transitions->isUnique(name)" });
		addAnnotation(getMealyStateMachine__UniqueStateNames__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.states->isUnique(name)" });
		addAnnotation(getMealyStateMachine__UniqueEventNames__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.events->isUnique(name)" });
		addAnnotation(getMealyStateMachine__UniqueOutputNames__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.outputs->isUnique(name)" });
		addAnnotation(getState__NameNotEmpty__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tnot self.name.oclIsUndefined() and self.name.size() > 0" });
		addAnnotation(getState__NameStartsWithUppercase__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.name.substring(1,1) = self.name.substring(1,1).toUpperCase()" });
		addAnnotation(getState__NameMinLength__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.name.size() >= 3" });
		addAnnotation(getTransition__NameNotEmpty__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tnot self.name.oclIsUndefined() and self.name.size() > 0" });
		addAnnotation(getTransition__NameStartsWithUppercase__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.name.substring(1,1) = self.name.substring(1,1).toUpperCase()" });
		addAnnotation(getTransition__NameMinLength__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.name.size() >= 3" });
		addAnnotation(getEvent__NameNotEmpty__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tnot self.name.oclIsUndefined() and self.name.size() > 0" });
		addAnnotation(getEvent__NameStartsWithUppercase__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.name.substring(1,1) = self.name.substring(1,1).toUpperCase()" });
		addAnnotation(getEvent__NameMinLength__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.name.size() >= 3" });
		addAnnotation(getOutput__NameNotEmpty__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tnot self.name.oclIsUndefined() and self.name.size() > 0" });
		addAnnotation(getOutput__NameStartsWithUppercase__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.name.substring(1,1) = self.name.substring(1,1).toUpperCase()" });
		addAnnotation(getOutput__NameMinLength__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tself.name.size() >= 3" });
	}

} //MealystatemachinePackageImpl
