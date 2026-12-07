/**
 */
package armurerie;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Arme</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link armurerie.Arme#getId <em>Id</em>}</li>
 *   <li>{@link armurerie.Arme#getNom <em>Nom</em>}</li>
 *   <li>{@link armurerie.Arme#getCalibre <em>Calibre</em>}</li>
 *   <li>{@link armurerie.Arme#getFabricant <em>Fabricant</em>}</li>
 *   <li>{@link armurerie.Arme#getPaysOrigine <em>Pays Origine</em>}</li>
 *   <li>{@link armurerie.Arme#getDescription <em>Description</em>}</li>
 *   <li>{@link armurerie.Arme#getCategorie <em>Categorie</em>}</li>
 *   <li>{@link armurerie.Arme#getComposants <em>Composants</em>}</li>
 *   <li>{@link armurerie.Arme#getModele3D <em>Modele3 D</em>}</li>
 * </ul>
 *
 * @see armurerie.ArmureriePackage#getArme()
 * @model
 * @generated
 */
public interface Arme extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(String)
	 * @see armurerie.ArmureriePackage#getArme_Id()
	 * @model id="true" required="true"
	 * @generated
	 */
	String getId();

	/**
	 * Sets the value of the '{@link armurerie.Arme#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(String value);

	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see armurerie.ArmureriePackage#getArme_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link armurerie.Arme#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Calibre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Calibre</em>' attribute.
	 * @see #setCalibre(String)
	 * @see armurerie.ArmureriePackage#getArme_Calibre()
	 * @model required="true"
	 * @generated
	 */
	String getCalibre();

	/**
	 * Sets the value of the '{@link armurerie.Arme#getCalibre <em>Calibre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Calibre</em>' attribute.
	 * @see #getCalibre()
	 * @generated
	 */
	void setCalibre(String value);

	/**
	 * Returns the value of the '<em><b>Fabricant</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Fabricant</em>' attribute.
	 * @see #setFabricant(String)
	 * @see armurerie.ArmureriePackage#getArme_Fabricant()
	 * @model
	 * @generated
	 */
	String getFabricant();

	/**
	 * Sets the value of the '{@link armurerie.Arme#getFabricant <em>Fabricant</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Fabricant</em>' attribute.
	 * @see #getFabricant()
	 * @generated
	 */
	void setFabricant(String value);

	/**
	 * Returns the value of the '<em><b>Pays Origine</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pays Origine</em>' attribute.
	 * @see #setPaysOrigine(String)
	 * @see armurerie.ArmureriePackage#getArme_PaysOrigine()
	 * @model
	 * @generated
	 */
	String getPaysOrigine();

	/**
	 * Sets the value of the '{@link armurerie.Arme#getPaysOrigine <em>Pays Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pays Origine</em>' attribute.
	 * @see #getPaysOrigine()
	 * @generated
	 */
	void setPaysOrigine(String value);

	/**
	 * Returns the value of the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see armurerie.ArmureriePackage#getArme_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link armurerie.Arme#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Categorie</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link armurerie.Categorie#getArmes <em>Armes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Categorie</em>' reference.
	 * @see #setCategorie(Categorie)
	 * @see armurerie.ArmureriePackage#getArme_Categorie()
	 * @see armurerie.Categorie#getArmes
	 * @model opposite="armes" required="true"
	 * @generated
	 */
	Categorie getCategorie();

	/**
	 * Sets the value of the '{@link armurerie.Arme#getCategorie <em>Categorie</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Categorie</em>' reference.
	 * @see #getCategorie()
	 * @generated
	 */
	void setCategorie(Categorie value);

	/**
	 * Returns the value of the '<em><b>Composants</b></em>' containment reference list.
	 * The list contents are of type {@link armurerie.Composant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Composants</em>' containment reference list.
	 * @see armurerie.ArmureriePackage#getArme_Composants()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Composant> getComposants();

	/**
	 * Returns the value of the '<em><b>Modele3 D</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Modele3 D</em>' containment reference.
	 * @see #setModele3D(Modele3D)
	 * @see armurerie.ArmureriePackage#getArme_Modele3D()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Modele3D getModele3D();

	/**
	 * Sets the value of the '{@link armurerie.Arme#getModele3D <em>Modele3 D</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Modele3 D</em>' containment reference.
	 * @see #getModele3D()
	 * @generated
	 */
	void setModele3D(Modele3D value);

} // Arme
