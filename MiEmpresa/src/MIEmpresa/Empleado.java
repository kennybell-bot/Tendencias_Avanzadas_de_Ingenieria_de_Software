/**
 */
package MIEmpresa;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Empleado</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link MIEmpresa.Empleado#getNombre <em>Nombre</em>}</li>
 *   <li>{@link MIEmpresa.Empleado#getId <em>Id</em>}</li>
 * </ul>
 *
 * @see MIEmpresa.MIEmpresaPackage#getEmpleado()
 * @model abstract="true"
 * @generated
 */
public interface Empleado extends EObject {
	/**
	 * Returns the value of the '<em><b>Nombre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nombre</em>' attribute.
	 * @see #setNombre(String)
	 * @see MIEmpresa.MIEmpresaPackage#getEmpleado_Nombre()
	 * @model unique="false"
	 * @generated
	 */
	String getNombre();

	/**
	 * Sets the value of the '{@link MIEmpresa.Empleado#getNombre <em>Nombre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nombre</em>' attribute.
	 * @see #getNombre()
	 * @generated
	 */
	void setNombre(String value);

	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(int)
	 * @see MIEmpresa.MIEmpresaPackage#getEmpleado_Id()
	 * @model id="true"
	 * @generated
	 */
	int getId();

	/**
	 * Sets the value of the '{@link MIEmpresa.Empleado#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(int value);

} // Empleado
