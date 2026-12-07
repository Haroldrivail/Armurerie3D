/**
 */
package armurerie;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Composant</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link armurerie.Composant#getNom <em>Nom</em>}</li>
 *   <li>{@link armurerie.Composant#getMateriau <em>Materiau</em>}</li>
 *   <li>{@link armurerie.Composant#getPoidsGrammes <em>Poids Grammes</em>}</li>
 *   <li>{@link armurerie.Composant#getDescription <em>Description</em>}</li>
 *   <li>{@link armurerie.Composant#getModele3D <em>Modele3 D</em>}</li>
 *   <li>{@link armurerie.Composant#getSousComposants <em>Sous Composants</em>}</li>
 * </ul>
 *
 * @see armurerie.ArmureriePackage#getComposant()
 * @model
 * @generated
 */
public interface Composant extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see armurerie.ArmureriePackage#getComposant_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link armurerie.Composant#getNom <em>Nom</em>}' attribute.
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
	 * @see armurerie.ArmureriePackage#getComposant_Materiau()
	 * @model
	 * @generated
	 */
	String getMateriau();

	/**
	 * Sets the value of the '{@link armurerie.Composant#getMateriau <em>Materiau</em>}' attribute.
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
	 * @see armurerie.ArmureriePackage#getComposant_PoidsGrammes()
	 * @model
	 * @generated
	 */
	int getPoidsGrammes();

	/**
	 * Sets the value of the '{@link armurerie.Composant#getPoidsGrammes <em>Poids Grammes</em>}' attribute.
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
	 * @see armurerie.ArmureriePackage#getComposant_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link armurerie.Composant#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Modele3 D</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Modele3 D</em>' containment reference.
	 * @see #setModele3D(Modele3D)
	 * @see armurerie.ArmureriePackage#getComposant_Modele3D()
	 * @model containment="true"
	 * @generated
	 */
	Modele3D getModele3D();

	/**
	 * Sets the value of the '{@link armurerie.Composant#getModele3D <em>Modele3 D</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Modele3 D</em>' containment reference.
	 * @see #getModele3D()
	 * @generated
	 */
	void setModele3D(Modele3D value);

	/**
	 * Returns the value of the '<em><b>Sous Composants</b></em>' containment reference list.
	 * The list contents are of type {@link armurerie.Composant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sous Composants</em>' containment reference list.
	 * @see armurerie.ArmureriePackage#getComposant_SousComposants()
	 * @model containment="true"
	 * @generated
	 */
	EList<Composant> getSousComposants();

} // Composant
