/**
 */
package MIEmpresa.impl;

import MIEmpresa.Empleado;
import MIEmpresa.Gerente;
import MIEmpresa.MIEmpresaPackage;

import java.util.Collection;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Gerente</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link MIEmpresa.impl.GerenteImpl#getEquipo <em>Equipo</em>}</li>
 * </ul>
 *
 * @generated
 */
public class GerenteImpl extends EmpleadoImpl implements Gerente {
	/**
	 * The cached value of the '{@link #getEquipo() <em>Equipo</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEquipo()
	 * @generated
	 * @ordered
	 */
	protected EList<Empleado> equipo;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected GerenteImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MIEmpresaPackage.Literals.GERENTE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Empleado> getEquipo() {
		if (equipo == null) {
			equipo = new EObjectResolvingEList<Empleado>(Empleado.class, this, MIEmpresaPackage.GERENTE__EQUIPO);
		}
		return equipo;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MIEmpresaPackage.GERENTE__EQUIPO:
				return getEquipo();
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
			case MIEmpresaPackage.GERENTE__EQUIPO:
				getEquipo().clear();
				getEquipo().addAll((Collection<? extends Empleado>)newValue);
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
			case MIEmpresaPackage.GERENTE__EQUIPO:
				getEquipo().clear();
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
			case MIEmpresaPackage.GERENTE__EQUIPO:
				return equipo != null && !equipo.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //GerenteImpl
