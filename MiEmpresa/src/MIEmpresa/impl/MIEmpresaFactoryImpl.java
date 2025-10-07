/**
 */
package MIEmpresa.impl;

import MIEmpresa.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class MIEmpresaFactoryImpl extends EFactoryImpl implements MIEmpresaFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static MIEmpresaFactory init() {
		try {
			MIEmpresaFactory theMIEmpresaFactory = (MIEmpresaFactory)EPackage.Registry.INSTANCE.getEFactory(MIEmpresaPackage.eNS_URI);
			if (theMIEmpresaFactory != null) {
				return theMIEmpresaFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new MIEmpresaFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MIEmpresaFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case MIEmpresaPackage.DESARROLLADOR: return createDesarrollador();
			case MIEmpresaPackage.GERENTE: return createGerente();
			case MIEmpresaPackage.EMPRESA: return createEmpresa();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Desarrollador createDesarrollador() {
		DesarrolladorImpl desarrollador = new DesarrolladorImpl();
		return desarrollador;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Gerente createGerente() {
		GerenteImpl gerente = new GerenteImpl();
		return gerente;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Empresa createEmpresa() {
		EmpresaImpl empresa = new EmpresaImpl();
		return empresa;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MIEmpresaPackage getMIEmpresaPackage() {
		return (MIEmpresaPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static MIEmpresaPackage getPackage() {
		return MIEmpresaPackage.eINSTANCE;
	}

} //MIEmpresaFactoryImpl
