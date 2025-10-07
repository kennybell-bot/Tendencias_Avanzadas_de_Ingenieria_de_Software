/**
 */
package MIEmpresa.impl;

import MIEmpresa.Empleado;
import MIEmpresa.Empresa;
import MIEmpresa.MIEmpresaPackage;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Empresa</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link MIEmpresa.impl.EmpresaImpl#getEmpleados <em>Empleados</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EmpresaImpl extends EmpleadoImpl implements Empresa {
	/**
	 * The cached value of the '{@link #getEmpleados() <em>Empleados</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEmpleados()
	 * @generated
	 * @ordered
	 */
	protected EList<Empleado> empleados;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EmpresaImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MIEmpresaPackage.Literals.EMPRESA;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Empleado> getEmpleados() {
		if (empleados == null) {
			empleados = new EObjectContainmentEList<Empleado>(Empleado.class, this, MIEmpresaPackage.EMPRESA__EMPLEADOS);
		}
		return empleados;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MIEmpresaPackage.EMPRESA__EMPLEADOS:
				return ((InternalEList<?>)getEmpleados()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MIEmpresaPackage.EMPRESA__EMPLEADOS:
				return getEmpleados();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case MIEmpresaPackage.EMPRESA__EMPLEADOS:
				getEmpleados().clear();
				getEmpleados().addAll((Collection<? extends Empleado>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case MIEmpresaPackage.EMPRESA__EMPLEADOS:
				getEmpleados().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case MIEmpresaPackage.EMPRESA__EMPLEADOS:
				return empleados != null && !empleados.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //EmpresaImpl
