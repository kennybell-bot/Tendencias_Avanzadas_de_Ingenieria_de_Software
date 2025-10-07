/**
 */
package MIEmpresa;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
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
 * @see MIEmpresa.MIEmpresaFactory
 * @model kind="package"
 * @generated
 */
public interface MIEmpresaPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "MIEmpresa";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://empresa";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "empresa";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	MIEmpresaPackage eINSTANCE = MIEmpresa.impl.MIEmpresaPackageImpl.init();

	/**
	 * The meta object id for the '{@link MIEmpresa.impl.EmpleadoImpl <em>Empleado</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see MIEmpresa.impl.EmpleadoImpl
	 * @see MIEmpresa.impl.MIEmpresaPackageImpl#getEmpleado()
	 * @generated
	 */
	int EMPLEADO = 0;

	/**
	 * The feature id for the '<em><b>Nombre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPLEADO__NOMBRE = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPLEADO__ID = 1;

	/**
	 * The number of structural features of the '<em>Empleado</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPLEADO_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Empleado</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPLEADO_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link MIEmpresa.impl.DesarrolladorImpl <em>Desarrollador</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see MIEmpresa.impl.DesarrolladorImpl
	 * @see MIEmpresa.impl.MIEmpresaPackageImpl#getDesarrollador()
	 * @generated
	 */
	int DESARROLLADOR = 1;

	/**
	 * The feature id for the '<em><b>Nombre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DESARROLLADOR__NOMBRE = EMPLEADO__NOMBRE;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DESARROLLADOR__ID = EMPLEADO__ID;

	/**
	 * The feature id for the '<em><b>Lenguaje Principal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DESARROLLADOR__LENGUAJE_PRINCIPAL = EMPLEADO_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Desarrollador</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DESARROLLADOR_FEATURE_COUNT = EMPLEADO_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Desarrollador</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DESARROLLADOR_OPERATION_COUNT = EMPLEADO_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link MIEmpresa.impl.GerenteImpl <em>Gerente</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see MIEmpresa.impl.GerenteImpl
	 * @see MIEmpresa.impl.MIEmpresaPackageImpl#getGerente()
	 * @generated
	 */
	int GERENTE = 2;

	/**
	 * The feature id for the '<em><b>Nombre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GERENTE__NOMBRE = EMPLEADO__NOMBRE;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GERENTE__ID = EMPLEADO__ID;

	/**
	 * The feature id for the '<em><b>Equipo</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GERENTE__EQUIPO = EMPLEADO_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Gerente</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GERENTE_FEATURE_COUNT = EMPLEADO_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Gerente</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GERENTE_OPERATION_COUNT = EMPLEADO_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link MIEmpresa.impl.EmpresaImpl <em>Empresa</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see MIEmpresa.impl.EmpresaImpl
	 * @see MIEmpresa.impl.MIEmpresaPackageImpl#getEmpresa()
	 * @generated
	 */
	int EMPRESA = 3;

	/**
	 * The feature id for the '<em><b>Nombre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPRESA__NOMBRE = EMPLEADO__NOMBRE;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPRESA__ID = EMPLEADO__ID;

	/**
	 * The feature id for the '<em><b>Empleados</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPRESA__EMPLEADOS = EMPLEADO_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Empresa</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPRESA_FEATURE_COUNT = EMPLEADO_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Empresa</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EMPRESA_OPERATION_COUNT = EMPLEADO_OPERATION_COUNT + 0;


	/**
	 * Returns the meta object for class '{@link MIEmpresa.Empleado <em>Empleado</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Empleado</em>'.
	 * @see MIEmpresa.Empleado
	 * @generated
	 */
	EClass getEmpleado();

	/**
	 * Returns the meta object for the attribute '{@link MIEmpresa.Empleado#getNombre <em>Nombre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nombre</em>'.
	 * @see MIEmpresa.Empleado#getNombre()
	 * @see #getEmpleado()
	 * @generated
	 */
	EAttribute getEmpleado_Nombre();

	/**
	 * Returns the meta object for the attribute '{@link MIEmpresa.Empleado#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see MIEmpresa.Empleado#getId()
	 * @see #getEmpleado()
	 * @generated
	 */
	EAttribute getEmpleado_Id();

	/**
	 * Returns the meta object for class '{@link MIEmpresa.Desarrollador <em>Desarrollador</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Desarrollador</em>'.
	 * @see MIEmpresa.Desarrollador
	 * @generated
	 */
	EClass getDesarrollador();

	/**
	 * Returns the meta object for the attribute '{@link MIEmpresa.Desarrollador#getLenguajePrincipal <em>Lenguaje Principal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Lenguaje Principal</em>'.
	 * @see MIEmpresa.Desarrollador#getLenguajePrincipal()
	 * @see #getDesarrollador()
	 * @generated
	 */
	EAttribute getDesarrollador_LenguajePrincipal();

	/**
	 * Returns the meta object for class '{@link MIEmpresa.Gerente <em>Gerente</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Gerente</em>'.
	 * @see MIEmpresa.Gerente
	 * @generated
	 */
	EClass getGerente();

	/**
	 * Returns the meta object for the reference list '{@link MIEmpresa.Gerente#getEquipo <em>Equipo</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Equipo</em>'.
	 * @see MIEmpresa.Gerente#getEquipo()
	 * @see #getGerente()
	 * @generated
	 */
	EReference getGerente_Equipo();

	/**
	 * Returns the meta object for class '{@link MIEmpresa.Empresa <em>Empresa</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Empresa</em>'.
	 * @see MIEmpresa.Empresa
	 * @generated
	 */
	EClass getEmpresa();

	/**
	 * Returns the meta object for the containment reference list '{@link MIEmpresa.Empresa#getEmpleados <em>Empleados</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Empleados</em>'.
	 * @see MIEmpresa.Empresa#getEmpleados()
	 * @see #getEmpresa()
	 * @generated
	 */
	EReference getEmpresa_Empleados();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	MIEmpresaFactory getMIEmpresaFactory();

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
		 * The meta object literal for the '{@link MIEmpresa.impl.EmpleadoImpl <em>Empleado</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see MIEmpresa.impl.EmpleadoImpl
		 * @see MIEmpresa.impl.MIEmpresaPackageImpl#getEmpleado()
		 * @generated
		 */
		EClass EMPLEADO = eINSTANCE.getEmpleado();

		/**
		 * The meta object literal for the '<em><b>Nombre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EMPLEADO__NOMBRE = eINSTANCE.getEmpleado_Nombre();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EMPLEADO__ID = eINSTANCE.getEmpleado_Id();

		/**
		 * The meta object literal for the '{@link MIEmpresa.impl.DesarrolladorImpl <em>Desarrollador</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see MIEmpresa.impl.DesarrolladorImpl
		 * @see MIEmpresa.impl.MIEmpresaPackageImpl#getDesarrollador()
		 * @generated
		 */
		EClass DESARROLLADOR = eINSTANCE.getDesarrollador();

		/**
		 * The meta object literal for the '<em><b>Lenguaje Principal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DESARROLLADOR__LENGUAJE_PRINCIPAL = eINSTANCE.getDesarrollador_LenguajePrincipal();

		/**
		 * The meta object literal for the '{@link MIEmpresa.impl.GerenteImpl <em>Gerente</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see MIEmpresa.impl.GerenteImpl
		 * @see MIEmpresa.impl.MIEmpresaPackageImpl#getGerente()
		 * @generated
		 */
		EClass GERENTE = eINSTANCE.getGerente();

		/**
		 * The meta object literal for the '<em><b>Equipo</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GERENTE__EQUIPO = eINSTANCE.getGerente_Equipo();

		/**
		 * The meta object literal for the '{@link MIEmpresa.impl.EmpresaImpl <em>Empresa</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see MIEmpresa.impl.EmpresaImpl
		 * @see MIEmpresa.impl.MIEmpresaPackageImpl#getEmpresa()
		 * @generated
		 */
		EClass EMPRESA = eINSTANCE.getEmpresa();

		/**
		 * The meta object literal for the '<em><b>Empleados</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EMPRESA__EMPLEADOS = eINSTANCE.getEmpresa_Empleados();

	}

} //MIEmpresaPackage
