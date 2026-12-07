/**
 */
package armurerieweb;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Scene Web GL</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link armurerieweb.SceneWebGL#getUrlModele <em>Url Modele</em>}</li>
 *   <li>{@link armurerieweb.SceneWebGL#getFormatWeb <em>Format Web</em>}</li>
 *   <li>{@link armurerieweb.SceneWebGL#getEchelle <em>Echelle</em>}</li>
 *   <li>{@link armurerieweb.SceneWebGL#getPosX <em>Pos X</em>}</li>
 *   <li>{@link armurerieweb.SceneWebGL#getPosY <em>Pos Y</em>}</li>
 *   <li>{@link armurerieweb.SceneWebGL#getPosZ <em>Pos Z</em>}</li>
 * </ul>
 *
 * @see armurerieweb.ArmureriewebPackage#getSceneWebGL()
 * @model
 * @generated
 */
public interface SceneWebGL extends EObject {
	/**
	 * Returns the value of the '<em><b>Url Modele</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Url Modele</em>' attribute.
	 * @see #setUrlModele(String)
	 * @see armurerieweb.ArmureriewebPackage#getSceneWebGL_UrlModele()
	 * @model required="true"
	 * @generated
	 */
	String getUrlModele();

	/**
	 * Sets the value of the '{@link armurerieweb.SceneWebGL#getUrlModele <em>Url Modele</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Url Modele</em>' attribute.
	 * @see #getUrlModele()
	 * @generated
	 */
	void setUrlModele(String value);

	/**
	 * Returns the value of the '<em><b>Format Web</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Format Web</em>' attribute.
	 * @see #setFormatWeb(String)
	 * @see armurerieweb.ArmureriewebPackage#getSceneWebGL_FormatWeb()
	 * @model required="true"
	 * @generated
	 */
	String getFormatWeb();

	/**
	 * Sets the value of the '{@link armurerieweb.SceneWebGL#getFormatWeb <em>Format Web</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Format Web</em>' attribute.
	 * @see #getFormatWeb()
	 * @generated
	 */
	void setFormatWeb(String value);

	/**
	 * Returns the value of the '<em><b>Echelle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Echelle</em>' attribute.
	 * @see #setEchelle(double)
	 * @see armurerieweb.ArmureriewebPackage#getSceneWebGL_Echelle()
	 * @model
	 * @generated
	 */
	double getEchelle();

	/**
	 * Sets the value of the '{@link armurerieweb.SceneWebGL#getEchelle <em>Echelle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Echelle</em>' attribute.
	 * @see #getEchelle()
	 * @generated
	 */
	void setEchelle(double value);

	/**
	 * Returns the value of the '<em><b>Pos X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pos X</em>' attribute.
	 * @see #setPosX(double)
	 * @see armurerieweb.ArmureriewebPackage#getSceneWebGL_PosX()
	 * @model
	 * @generated
	 */
	double getPosX();

	/**
	 * Sets the value of the '{@link armurerieweb.SceneWebGL#getPosX <em>Pos X</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pos X</em>' attribute.
	 * @see #getPosX()
	 * @generated
	 */
	void setPosX(double value);

	/**
	 * Returns the value of the '<em><b>Pos Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pos Y</em>' attribute.
	 * @see #setPosY(double)
	 * @see armurerieweb.ArmureriewebPackage#getSceneWebGL_PosY()
	 * @model
	 * @generated
	 */
	double getPosY();

	/**
	 * Sets the value of the '{@link armurerieweb.SceneWebGL#getPosY <em>Pos Y</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pos Y</em>' attribute.
	 * @see #getPosY()
	 * @generated
	 */
	void setPosY(double value);

	/**
	 * Returns the value of the '<em><b>Pos Z</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pos Z</em>' attribute.
	 * @see #setPosZ(double)
	 * @see armurerieweb.ArmureriewebPackage#getSceneWebGL_PosZ()
	 * @model
	 * @generated
	 */
	double getPosZ();

	/**
	 * Sets the value of the '{@link armurerieweb.SceneWebGL#getPosZ <em>Pos Z</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pos Z</em>' attribute.
	 * @see #getPosZ()
	 * @generated
	 */
	void setPosZ(double value);

} // SceneWebGL
