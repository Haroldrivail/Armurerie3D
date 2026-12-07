/**
 */
package armurerie;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Modele3 D</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link armurerie.Modele3D#getCheminFichier <em>Chemin Fichier</em>}</li>
 *   <li>{@link armurerie.Modele3D#getFormat <em>Format</em>}</li>
 *   <li>{@link armurerie.Modele3D#getEchelle <em>Echelle</em>}</li>
 *   <li>{@link armurerie.Modele3D#getPositionX <em>Position X</em>}</li>
 *   <li>{@link armurerie.Modele3D#getPositionY <em>Position Y</em>}</li>
 *   <li>{@link armurerie.Modele3D#getPositionZ <em>Position Z</em>}</li>
 * </ul>
 *
 * @see armurerie.ArmureriePackage#getModele3D()
 * @model
 * @generated
 */
public interface Modele3D extends EObject {
	/**
	 * Returns the value of the '<em><b>Chemin Fichier</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Chemin Fichier</em>' attribute.
	 * @see #setCheminFichier(String)
	 * @see armurerie.ArmureriePackage#getModele3D_CheminFichier()
	 * @model required="true"
	 * @generated
	 */
	String getCheminFichier();

	/**
	 * Sets the value of the '{@link armurerie.Modele3D#getCheminFichier <em>Chemin Fichier</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Chemin Fichier</em>' attribute.
	 * @see #getCheminFichier()
	 * @generated
	 */
	void setCheminFichier(String value);

	/**
	 * Returns the value of the '<em><b>Format</b></em>' attribute.
	 * The default value is <code>"GLTF"</code>.
	 * The literals are from the enumeration {@link armurerie.FormatFichier3D}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Format</em>' attribute.
	 * @see armurerie.FormatFichier3D
	 * @see #setFormat(FormatFichier3D)
	 * @see armurerie.ArmureriePackage#getModele3D_Format()
	 * @model default="GLTF" required="true"
	 * @generated
	 */
	FormatFichier3D getFormat();

	/**
	 * Sets the value of the '{@link armurerie.Modele3D#getFormat <em>Format</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Format</em>' attribute.
	 * @see armurerie.FormatFichier3D
	 * @see #getFormat()
	 * @generated
	 */
	void setFormat(FormatFichier3D value);

	/**
	 * Returns the value of the '<em><b>Echelle</b></em>' attribute.
	 * The default value is <code>"1.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Echelle</em>' attribute.
	 * @see #setEchelle(double)
	 * @see armurerie.ArmureriePackage#getModele3D_Echelle()
	 * @model default="1.0"
	 * @generated
	 */
	double getEchelle();

	/**
	 * Sets the value of the '{@link armurerie.Modele3D#getEchelle <em>Echelle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Echelle</em>' attribute.
	 * @see #getEchelle()
	 * @generated
	 */
	void setEchelle(double value);

	/**
	 * Returns the value of the '<em><b>Position X</b></em>' attribute.
	 * The default value is <code>"0.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Position X</em>' attribute.
	 * @see #setPositionX(double)
	 * @see armurerie.ArmureriePackage#getModele3D_PositionX()
	 * @model default="0.0"
	 * @generated
	 */
	double getPositionX();

	/**
	 * Sets the value of the '{@link armurerie.Modele3D#getPositionX <em>Position X</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Position X</em>' attribute.
	 * @see #getPositionX()
	 * @generated
	 */
	void setPositionX(double value);

	/**
	 * Returns the value of the '<em><b>Position Y</b></em>' attribute.
	 * The default value is <code>"0.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Position Y</em>' attribute.
	 * @see #setPositionY(double)
	 * @see armurerie.ArmureriePackage#getModele3D_PositionY()
	 * @model default="0.0"
	 * @generated
	 */
	double getPositionY();

	/**
	 * Sets the value of the '{@link armurerie.Modele3D#getPositionY <em>Position Y</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Position Y</em>' attribute.
	 * @see #getPositionY()
	 * @generated
	 */
	void setPositionY(double value);

	/**
	 * Returns the value of the '<em><b>Position Z</b></em>' attribute.
	 * The default value is <code>"0.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Position Z</em>' attribute.
	 * @see #setPositionZ(double)
	 * @see armurerie.ArmureriePackage#getModele3D_PositionZ()
	 * @model default="0.0"
	 * @generated
	 */
	double getPositionZ();

	/**
	 * Sets the value of the '{@link armurerie.Modele3D#getPositionZ <em>Position Z</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Position Z</em>' attribute.
	 * @see #getPositionZ()
	 * @generated
	 */
	void setPositionZ(double value);

} // Modele3D
