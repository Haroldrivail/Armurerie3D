/**
 */
package armurerie;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Catalogue</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link armurerie.Catalogue#getNom <em>Nom</em>}</li>
 *   <li>{@link armurerie.Catalogue#getCategories <em>Categories</em>}</li>
 *   <li>{@link armurerie.Catalogue#getArmes <em>Armes</em>}</li>
 * </ul>
 *
 * @see armurerie.ArmureriePackage#getCatalogue()
 * @model
 * @generated
 */
public interface Catalogue extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see armurerie.ArmureriePackage#getCatalogue_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link armurerie.Catalogue#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Categories</b></em>' containment reference list.
	 * The list contents are of type {@link armurerie.Categorie}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Categories</em>' containment reference list.
	 * @see armurerie.ArmureriePackage#getCatalogue_Categories()
	 * @model containment="true"
	 * @generated
	 */
	EList<Categorie> getCategories();

	/**
	 * Returns the value of the '<em><b>Armes</b></em>' containment reference list.
	 * The list contents are of type {@link armurerie.Arme}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Armes</em>' containment reference list.
	 * @see armurerie.ArmureriePackage#getCatalogue_Armes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Arme> getArmes();

} // Catalogue
