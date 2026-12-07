/**
 */
package armurerieweb;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Composant Vue</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link armurerieweb.ComposantVue#getNom <em>Nom</em>}</li>
 *   <li>{@link armurerieweb.ComposantVue#getMateriau <em>Materiau</em>}</li>
 *   <li>{@link armurerieweb.ComposantVue#getPoidsGrammes <em>Poids Grammes</em>}</li>
 *   <li>{@link armurerieweb.ComposantVue#getDescription <em>Description</em>}</li>
 *   <li>{@link armurerieweb.ComposantVue#getNiveauProfondeur <em>Niveau Profondeur</em>}</li>
 *   <li>{@link armurerieweb.ComposantVue#isASousComposants <em>ASous Composants</em>}</li>
 *   <li>{@link armurerieweb.ComposantVue#getUrlModeleSpecifique <em>Url Modele Specifique</em>}</li>
 *   <li>{@link armurerieweb.ComposantVue#getSousPieces <em>Sous Pieces</em>}</li>
 * </ul>
 *
 * @see armurerieweb.ArmureriewebPackage#getComposantVue()
 * @model
 * @generated
 */
public interface ComposantVue extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see armurerieweb.ArmureriewebPackage#getComposantVue_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link armurerieweb.ComposantVue#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Materiau</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Materiau</em>' attribute.
	 * @see #setMateriau(String)
	 * @see armurerieweb.ArmureriewebPackage#getComposantVue_Materiau()
	 * @model
	 * @generated
	 */
	String getMateriau();

	/**
	 * Sets the value of the '{@link armurerieweb.ComposantVue#getMateriau <em>Materiau</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Materiau</em>' attribute.
	 * @see #getMateriau()
	 * @generated
	 */
	void setMateriau(String value);

	/**
	 * Returns the value of the '<em><b>Poids Grammes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Poids Grammes</em>' attribute.
	 * @see #setPoidsGrammes(int)
	 * @see armurerieweb.ArmureriewebPackage#getComposantVue_PoidsGrammes()
	 * @model
	 * @generated
	 */
	int getPoidsGrammes();

	/**
	 * Sets the value of the '{@link armurerieweb.ComposantVue#getPoidsGrammes <em>Poids Grammes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Poids Grammes</em>' attribute.
	 * @see #getPoidsGrammes()
	 * @generated
	 */
	void setPoidsGrammes(int value);

	/**
	 * Returns the value of the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see armurerieweb.ArmureriewebPackage#getComposantVue_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link armurerieweb.ComposantVue#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Niveau Profondeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Niveau Profondeur</em>' attribute.
	 * @see #setNiveauProfondeur(int)
	 * @see armurerieweb.ArmureriewebPackage#getComposantVue_NiveauProfondeur()
	 * @model
	 * @generated
	 */
	int getNiveauProfondeur();

	/**
	 * Sets the value of the '{@link armurerieweb.ComposantVue#getNiveauProfondeur <em>Niveau Profondeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Niveau Profondeur</em>' attribute.
	 * @see #getNiveauProfondeur()
	 * @generated
	 */
	void setNiveauProfondeur(int value);

	/**
	 * Returns the value of the '<em><b>ASous Composants</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>ASous Composants</em>' attribute.
	 * @see #setASousComposants(boolean)
	 * @see armurerieweb.ArmureriewebPackage#getComposantVue_ASousComposants()
	 * @model
	 * @generated
	 */
	boolean isASousComposants();

	/**
	 * Sets the value of the '{@link armurerieweb.ComposantVue#isASousComposants <em>ASous Composants</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>ASous Composants</em>' attribute.
	 * @see #isASousComposants()
	 * @generated
	 */
	void setASousComposants(boolean value);

	/**
	 * Returns the value of the '<em><b>Url Modele Specifique</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Url Modele Specifique</em>' attribute.
	 * @see #setUrlModeleSpecifique(String)
	 * @see armurerieweb.ArmureriewebPackage#getComposantVue_UrlModeleSpecifique()
	 * @model
	 * @generated
	 */
	String getUrlModeleSpecifique();

	/**
	 * Sets the value of the '{@link armurerieweb.ComposantVue#getUrlModeleSpecifique <em>Url Modele Specifique</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Url Modele Specifique</em>' attribute.
	 * @see #getUrlModeleSpecifique()
	 * @generated
	 */
	void setUrlModeleSpecifique(String value);

	/**
	 * Returns the value of the '<em><b>Sous Pieces</b></em>' containment reference list.
	 * The list contents are of type {@link armurerieweb.ComposantVue}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sous Pieces</em>' containment reference list.
	 * @see armurerieweb.ArmureriewebPackage#getComposantVue_SousPieces()
	 * @model containment="true"
	 * @generated
	 */
	EList<ComposantVue> getSousPieces();

} // ComposantVue
