/**
 */
package MIEmpresa;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Empresa</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link MIEmpresa.Empresa#getEmpleados <em>Empleados</em>}</li>
 * </ul>
 *
 * @see MIEmpresa.MIEmpresaPackage#getEmpresa()
 * @model
 * @generated
 */
public interface Empresa extends Empleado {
	/**
	 * Returns the value of the '<em><b>Empleados</b></em>' containment reference list.
	 * The list contents are of type {@link MIEmpresa.Empleado}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Empleados</em>' containment reference list.
	 * @see MIEmpresa.MIEmpresaPackage#getEmpresa_Empleados()
	 * @model containment="true"
	 * @generated
	 */
	EList<Empleado> getEmpleados();

} // Empresa
