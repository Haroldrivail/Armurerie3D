/**
 */
package armurerieweb;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Page Detail Arme</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link armurerieweb.PageDetailArme#getIdentifiant <em>Identifiant</em>}</li>
 *   <li>{@link armurerieweb.PageDetailArme#getTitre <em>Titre</em>}</li>
 *   <li>{@link armurerieweb.PageDetailArme#getSousTitre <em>Sous Titre</em>}</li>
 *   <li>{@link armurerieweb.PageDetailArme#getNomCategorie <em>Nom Categorie</em>}</li>
 *   <li>{@link armurerieweb.PageDetailArme#getSlugCategorie <em>Slug Categorie</em>}</li>
 *   <li>{@link armurerieweb.PageDetailArme#getPaysOrigine <em>Pays Origine</em>}</li>
 *   <li>{@link armurerieweb.PageDetailArme#getResume <em>Resume</em>}</li>
 *   <li>{@link armurerieweb.PageDetailArme#getPoidsTotalGrammes <em>Poids Total Grammes</em>}</li>
 *   <li>{@link armurerieweb.PageDetailArme#getNbComposants <em>Nb Composants</em>}</li>
 *   <li>{@link armurerieweb.PageDetailArme#getScene3D <em>Scene3 D</em>}</li>
 *   <li>{@link armurerieweb.PageDetailArme#getFichesComposants <em>Fiches Composants</em>}</li>
 * </ul>
 *
 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme()
 * @model
 * @generated
 */
public interface PageDetailArme extends EObject {
	/**
	 * Returns the value of the '<em><b>Identifiant</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Identifiant</em>' attribute.
	 * @see #setIdentifiant(String)
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_Identifiant()
	 * @model required="true"
	 * @generated
	 */
	String getIdentifiant();

	/**
	 * Sets the value of the '{@link armurerieweb.PageDetailArme#getIdentifiant <em>Identifiant</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Identifiant</em>' attribute.
	 * @see #getIdentifiant()
	 * @generated
	 */
	void setIdentifiant(String value);

	/**
	 * Returns the value of the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Titre</em>' attribute.
	 * @see #setTitre(String)
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_Titre()
	 * @model required="true"
	 * @generated
	 */
	String getTitre();

	/**
	 * Sets the value of the '{@link armurerieweb.PageDetailArme#getTitre <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Titre</em>' attribute.
	 * @see #getTitre()
	 * @generated
	 */
	void setTitre(String value);

	/**
	 * Returns the value of the '<em><b>Sous Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sous Titre</em>' attribute.
	 * @see #setSousTitre(String)
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_SousTitre()
	 * @model
	 * @generated
	 */
	String getSousTitre();

	/**
	 * Sets the value of the '{@link armurerieweb.PageDetailArme#getSousTitre <em>Sous Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Sous Titre</em>' attribute.
	 * @see #getSousTitre()
	 * @generated
	 */
	void setSousTitre(String value);

	/**
	 * Returns the value of the '<em><b>Nom Categorie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom Categorie</em>' attribute.
	 * @see #setNomCategorie(String)
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_NomCategorie()
	 * @model required="true"
	 * @generated
	 */
	String getNomCategorie();

	/**
	 * Sets the value of the '{@link armurerieweb.PageDetailArme#getNomCategorie <em>Nom Categorie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom Categorie</em>' attribute.
	 * @see #getNomCategorie()
	 * @generated
	 */
	void setNomCategorie(String value);

	/**
	 * Returns the value of the '<em><b>Slug Categorie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Slug Categorie</em>' attribute.
	 * @see #setSlugCategorie(String)
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_SlugCategorie()
	 * @model required="true"
	 * @generated
	 */
	String getSlugCategorie();

	/**
	 * Sets the value of the '{@link armurerieweb.PageDetailArme#getSlugCategorie <em>Slug Categorie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Slug Categorie</em>' attribute.
	 * @see #getSlugCategorie()
	 * @generated
	 */
	void setSlugCategorie(String value);

	/**
	 * Returns the value of the '<em><b>Pays Origine</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pays Origine</em>' attribute.
	 * @see #setPaysOrigine(String)
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_PaysOrigine()
	 * @model
	 * @generated
	 */
	String getPaysOrigine();

	/**
	 * Sets the value of the '{@link armurerieweb.PageDetailArme#getPaysOrigine <em>Pays Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pays Origine</em>' attribute.
	 * @see #getPaysOrigine()
	 * @generated
	 */
	void setPaysOrigine(String value);

	/**
	 * Returns the value of the '<em><b>Resume</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resume</em>' attribute.
	 * @see #setResume(String)
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_Resume()
	 * @model
	 * @generated
	 */
	String getResume();

	/**
	 * Sets the value of the '{@link armurerieweb.PageDetailArme#getResume <em>Resume</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Resume</em>' attribute.
	 * @see #getResume()
	 * @generated
	 */
	void setResume(String value);

	/**
	 * Returns the value of the '<em><b>Poids Total Grammes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Poids Total Grammes</em>' attribute.
	 * @see #setPoidsTotalGrammes(int)
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_PoidsTotalGrammes()
	 * @model
	 * @generated
	 */
	int getPoidsTotalGrammes();

	/**
	 * Sets the value of the '{@link armurerieweb.PageDetailArme#getPoidsTotalGrammes <em>Poids Total Grammes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Poids Total Grammes</em>' attribute.
	 * @see #getPoidsTotalGrammes()
	 * @generated
	 */
	void setPoidsTotalGrammes(int value);

	/**
	 * Returns the value of the '<em><b>Nb Composants</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nb Composants</em>' attribute.
	 * @see #setNbComposants(int)
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_NbComposants()
	 * @model
	 * @generated
	 */
	int getNbComposants();

	/**
	 * Sets the value of the '{@link armurerieweb.PageDetailArme#getNbComposants <em>Nb Composants</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nb Composants</em>' attribute.
	 * @see #getNbComposants()
	 * @generated
	 */
	void setNbComposants(int value);

	/**
	 * Returns the value of the '<em><b>Scene3 D</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Scene3 D</em>' containment reference.
	 * @see #setScene3D(SceneWebGL)
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_Scene3D()
	 * @model containment="true" required="true"
	 * @generated
	 */
	SceneWebGL getScene3D();

	/**
	 * Sets the value of the '{@link armurerieweb.PageDetailArme#getScene3D <em>Scene3 D</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Scene3 D</em>' containment reference.
	 * @see #getScene3D()
	 * @generated
	 */
	void setScene3D(SceneWebGL value);

	/**
	 * Returns the value of the '<em><b>Fiches Composants</b></em>' containment reference list.
	 * The list contents are of type {@link armurerieweb.ComposantVue}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Fiches Composants</em>' containment reference list.
	 * @see armurerieweb.ArmureriewebPackage#getPageDetailArme_FichesComposants()
	 * @model containment="true"
	 * @generated
	 */
	EList<ComposantVue> getFichesComposants();

} // PageDetailArme
