/**
 */
package armurerieweb;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Site Web Armurerie</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link armurerieweb.SiteWebArmurerie#getTitreSite <em>Titre Site</em>}</li>
 *   <li>{@link armurerieweb.SiteWebArmurerie#getNbTotalArmes <em>Nb Total Armes</em>}</li>
 *   <li>{@link armurerieweb.SiteWebArmurerie#getCategoriesMenu <em>Categories Menu</em>}</li>
 *   <li>{@link armurerieweb.SiteWebArmurerie#getPagesArmes <em>Pages Armes</em>}</li>
 * </ul>
 *
 * @see armurerieweb.ArmureriewebPackage#getSiteWebArmurerie()
 * @model
 * @generated
 */
public interface SiteWebArmurerie extends EObject {
	/**
	 * Returns the value of the '<em><b>Titre Site</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Titre Site</em>' attribute.
	 * @see #setTitreSite(String)
	 * @see armurerieweb.ArmureriewebPackage#getSiteWebArmurerie_TitreSite()
	 * @model required="true"
	 * @generated
	 */
	String getTitreSite();

	/**
	 * Sets the value of the '{@link armurerieweb.SiteWebArmurerie#getTitreSite <em>Titre Site</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Titre Site</em>' attribute.
	 * @see #getTitreSite()
	 * @generated
	 */
	void setTitreSite(String value);

	/**
	 * Returns the value of the '<em><b>Nb Total Armes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nb Total Armes</em>' attribute.
	 * @see #setNbTotalArmes(int)
	 * @see armurerieweb.ArmureriewebPackage#getSiteWebArmurerie_NbTotalArmes()
	 * @model
	 * @generated
	 */
	int getNbTotalArmes();

	/**
	 * Sets the value of the '{@link armurerieweb.SiteWebArmurerie#getNbTotalArmes <em>Nb Total Armes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nb Total Armes</em>' attribute.
	 * @see #getNbTotalArmes()
	 * @generated
	 */
	void setNbTotalArmes(int value);

	/**
	 * Returns the value of the '<em><b>Categories Menu</b></em>' containment reference list.
	 * The list contents are of type {@link armurerieweb.MenuItem}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Categories Menu</em>' containment reference list.
	 * @see armurerieweb.ArmureriewebPackage#getSiteWebArmurerie_CategoriesMenu()
	 * @model containment="true"
	 * @generated
	 */
	EList<MenuItem> getCategoriesMenu();

	/**
	 * Returns the value of the '<em><b>Pages Armes</b></em>' containment reference list.
	 * The list contents are of type {@link armurerieweb.PageDetailArme}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pages Armes</em>' containment reference list.
	 * @see armurerieweb.ArmureriewebPackage#getSiteWebArmurerie_PagesArmes()
	 * @model containment="true"
	 * @generated
	 */
	EList<PageDetailArme> getPagesArmes();

} // SiteWebArmurerie
