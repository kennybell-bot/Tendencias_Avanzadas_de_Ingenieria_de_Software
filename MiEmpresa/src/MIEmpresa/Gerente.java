/**
 */
package MIEmpresa;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Gerente</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link MIEmpresa.Gerente#getEquipo <em>Equipo</em>}</li>
 * </ul>
 *
 * @see MIEmpresa.MIEmpresaPackage#getGerente()
 * @model
 * @generated
 */
public interface Gerente extends Empleado {
	/**
	 * Returns the value of the '<em><b>Equipo</b></em>' reference list.
	 * The list contents are of type {@link MIEmpresa.Empleado}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Equipo</em>' reference list.
	 * @see MIEmpresa.MIEmpresaPackage#getGerente_Equipo()
	 * @model
	 * @generated
	 */
	EList<Empleado> getEquipo();

} // Gerente
