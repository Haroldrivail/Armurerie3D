/**
 */
package armurerieweb;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see armurerieweb.ArmureriewebPackage
 * @generated
 */
public interface ArmureriewebFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ArmureriewebFactory eINSTANCE = armurerieweb.impl.ArmureriewebFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Site Web Armurerie</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Site Web Armurerie</em>'.
	 * @generated
	 */
	SiteWebArmurerie createSiteWebArmurerie();

	/**
	 * Returns a new object of class '<em>Menu Item</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Menu Item</em>'.
	 * @generated
	 */
	MenuItem createMenuItem();

	/**
	 * Returns a new object of class '<em>Page Detail Arme</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Page Detail Arme</em>'.
	 * @generated
	 */
	PageDetailArme createPageDetailArme();

	/**
	 * Returns a new object of class '<em>Scene Web GL</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Scene Web GL</em>'.
	 * @generated
	 */
	SceneWebGL createSceneWebGL();

	/**
	 * Returns a new object of class '<em>Composant Vue</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Composant Vue</em>'.
	 * @generated
	 */
	ComposantVue createComposantVue();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	ArmureriewebPackage getArmureriewebPackage();

} //ArmureriewebFactory
