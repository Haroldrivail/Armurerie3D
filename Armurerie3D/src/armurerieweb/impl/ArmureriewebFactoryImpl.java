/**
 */
package armurerieweb.impl;

import armurerieweb.*;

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
public class ArmureriewebFactoryImpl extends EFactoryImpl implements ArmureriewebFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static ArmureriewebFactory init() {
		try {
			ArmureriewebFactory theArmureriewebFactory = (ArmureriewebFactory)EPackage.Registry.INSTANCE.getEFactory(ArmureriewebPackage.eNS_URI);
			if (theArmureriewebFactory != null) {
				return theArmureriewebFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new ArmureriewebFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ArmureriewebFactoryImpl() {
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
			case ArmureriewebPackage.SITE_WEB_ARMURERIE: return createSiteWebArmurerie();
			case ArmureriewebPackage.MENU_ITEM: return createMenuItem();
			case ArmureriewebPackage.PAGE_DETAIL_ARME: return createPageDetailArme();
			case ArmureriewebPackage.SCENE_WEB_GL: return createSceneWebGL();
			case ArmureriewebPackage.COMPOSANT_VUE: return createComposantVue();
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
	public SiteWebArmurerie createSiteWebArmurerie() {
		SiteWebArmurerieImpl siteWebArmurerie = new SiteWebArmurerieImpl();
		return siteWebArmurerie;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MenuItem createMenuItem() {
		MenuItemImpl menuItem = new MenuItemImpl();
		return menuItem;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PageDetailArme createPageDetailArme() {
		PageDetailArmeImpl pageDetailArme = new PageDetailArmeImpl();
		return pageDetailArme;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SceneWebGL createSceneWebGL() {
		SceneWebGLImpl sceneWebGL = new SceneWebGLImpl();
		return sceneWebGL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ComposantVue createComposantVue() {
		ComposantVueImpl composantVue = new ComposantVueImpl();
		return composantVue;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ArmureriewebPackage getArmureriewebPackage() {
		return (ArmureriewebPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static ArmureriewebPackage getPackage() {
		return ArmureriewebPackage.eINSTANCE;
	}

} //ArmureriewebFactoryImpl
