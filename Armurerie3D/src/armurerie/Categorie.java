/**
 */
package armurerie;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Categorie</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link armurerie.Categorie#getNom <em>Nom</em>}</li>
 *   <li>{@link armurerie.Categorie#getDescription <em>Description</em>}</li>
 *   <li>{@link armurerie.Categorie#getArmes <em>Armes</em>}</li>
 * </ul>
 *
 * @see armurerie.ArmureriePackage#getCategorie()
 * @model
 * @generated
 */
public interface Categorie extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see armurerie.ArmureriePackage#getCategorie_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link armurerie.Categorie#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see armurerie.ArmureriePackage#getCategorie_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link armurerie.Categorie#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Armes</b></em>' reference list.
	 * The list contents are of type {@link armurerie.Arme}.
	 * It is bidirectional and its opposite is '{@link armurerie.Arme#getCategorie <em>Categorie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Armes</em>' reference list.
	 * @see armurerie.ArmureriePackage#getCategorie_Armes()
	 * @see armurerie.Arme#getCategorie
	 * @model opposite="categorie"
	 * @generated
	 */
	EList<Arme> getArmes();

} // Categorie
