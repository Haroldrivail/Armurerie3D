/**
 */
package armurerieweb.impl;

import armurerieweb.ArmureriewebPackage;
import armurerieweb.SceneWebGL;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Scene Web GL</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link armurerieweb.impl.SceneWebGLImpl#getUrlModele <em>Url Modele</em>}</li>
 *   <li>{@link armurerieweb.impl.SceneWebGLImpl#getFormatWeb <em>Format Web</em>}</li>
 *   <li>{@link armurerieweb.impl.SceneWebGLImpl#getEchelle <em>Echelle</em>}</li>
 *   <li>{@link armurerieweb.impl.SceneWebGLImpl#getPosX <em>Pos X</em>}</li>
 *   <li>{@link armurerieweb.impl.SceneWebGLImpl#getPosY <em>Pos Y</em>}</li>
 *   <li>{@link armurerieweb.impl.SceneWebGLImpl#getPosZ <em>Pos Z</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SceneWebGLImpl extends MinimalEObjectImpl.Container implements SceneWebGL {
	/**
	 * The default value of the '{@link #getUrlModele() <em>Url Modele</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUrlModele()
	 * @generated
	 * @ordered
	 */
	protected static final String URL_MODELE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getUrlModele() <em>Url Modele</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUrlModele()
	 * @generated
	 * @ordered
	 */
	protected String urlModele = URL_MODELE_EDEFAULT;

	/**
	 * The default value of the '{@link #getFormatWeb() <em>Format Web</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFormatWeb()
	 * @generated
	 * @ordered
	 */
	protected static final String FORMAT_WEB_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getFormatWeb() <em>Format Web</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFormatWeb()
	 * @generated
	 * @ordered
	 */
	protected String formatWeb = FORMAT_WEB_EDEFAULT;

	/**
	 * The default value of the '{@link #getEchelle() <em>Echelle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEchelle()
	 * @generated
	 * @ordered
	 */
	protected static final double ECHELLE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getEchelle() <em>Echelle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEchelle()
	 * @generated
	 * @ordered
	 */
	protected double echelle = ECHELLE_EDEFAULT;

	/**
	 * The default value of the '{@link #getPosX() <em>Pos X</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosX()
	 * @generated
	 * @ordered
	 */
	protected static final double POS_X_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getPosX() <em>Pos X</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosX()
	 * @generated
	 * @ordered
	 */
	protected double posX = POS_X_EDEFAULT;

	/**
	 * The default value of the '{@link #getPosY() <em>Pos Y</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosY()
	 * @generated
	 * @ordered
	 */
	protected static final double POS_Y_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getPosY() <em>Pos Y</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosY()
	 * @generated
	 * @ordered
	 */
	protected double posY = POS_Y_EDEFAULT;

	/**
	 * The default value of the '{@link #getPosZ() <em>Pos Z</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosZ()
	 * @generated
	 * @ordered
	 */
	protected static final double POS_Z_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getPosZ() <em>Pos Z</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosZ()
	 * @generated
	 * @ordered
	 */
	protected double posZ = POS_Z_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SceneWebGLImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ArmureriewebPackage.Literals.SCENE_WEB_GL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getUrlModele() {
		return urlModele;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setUrlModele(String newUrlModele) {
		String oldUrlModele = urlModele;
		urlModele = newUrlModele;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.SCENE_WEB_GL__URL_MODELE, oldUrlModele, urlModele));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getFormatWeb() {
		return formatWeb;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFormatWeb(String newFormatWeb) {
		String oldFormatWeb = formatWeb;
		formatWeb = newFormatWeb;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.SCENE_WEB_GL__FORMAT_WEB, oldFormatWeb, formatWeb));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getEchelle() {
		return echelle;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEchelle(double newEchelle) {
		double oldEchelle = echelle;
		echelle = newEchelle;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.SCENE_WEB_GL__ECHELLE, oldEchelle, echelle));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPosX() {
		return posX;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPosX(double newPosX) {
		double oldPosX = posX;
		posX = newPosX;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.SCENE_WEB_GL__POS_X, oldPosX, posX));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPosY() {
		return posY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPosY(double newPosY) {
		double oldPosY = posY;
		posY = newPosY;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.SCENE_WEB_GL__POS_Y, oldPosY, posY));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPosZ() {
		return posZ;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPosZ(double newPosZ) {
		double oldPosZ = posZ;
		posZ = newPosZ;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.SCENE_WEB_GL__POS_Z, oldPosZ, posZ));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ArmureriewebPackage.SCENE_WEB_GL__URL_MODELE:
				return getUrlModele();
			case ArmureriewebPackage.SCENE_WEB_GL__FORMAT_WEB:
				return getFormatWeb();
			case ArmureriewebPackage.SCENE_WEB_GL__ECHELLE:
				return getEchelle();
			case ArmureriewebPackage.SCENE_WEB_GL__POS_X:
				return getPosX();
			case ArmureriewebPackage.SCENE_WEB_GL__POS_Y:
				return getPosY();
			case ArmureriewebPackage.SCENE_WEB_GL__POS_Z:
				return getPosZ();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case ArmureriewebPackage.SCENE_WEB_GL__URL_MODELE:
				setUrlModele((String)newValue);
				return;
			case ArmureriewebPackage.SCENE_WEB_GL__FORMAT_WEB:
				setFormatWeb((String)newValue);
				return;
			case ArmureriewebPackage.SCENE_WEB_GL__ECHELLE:
				setEchelle((Double)newValue);
				return;
			case ArmureriewebPackage.SCENE_WEB_GL__POS_X:
				setPosX((Double)newValue);
				return;
			case ArmureriewebPackage.SCENE_WEB_GL__POS_Y:
				setPosY((Double)newValue);
				return;
			case ArmureriewebPackage.SCENE_WEB_GL__POS_Z:
				setPosZ((Double)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case ArmureriewebPackage.SCENE_WEB_GL__URL_MODELE:
				setUrlModele(URL_MODELE_EDEFAULT);
				return;
			case ArmureriewebPackage.SCENE_WEB_GL__FORMAT_WEB:
				setFormatWeb(FORMAT_WEB_EDEFAULT);
				return;
			case ArmureriewebPackage.SCENE_WEB_GL__ECHELLE:
				setEchelle(ECHELLE_EDEFAULT);
				return;
			case ArmureriewebPackage.SCENE_WEB_GL__POS_X:
				setPosX(POS_X_EDEFAULT);
				return;
			case ArmureriewebPackage.SCENE_WEB_GL__POS_Y:
				setPosY(POS_Y_EDEFAULT);
				return;
			case ArmureriewebPackage.SCENE_WEB_GL__POS_Z:
				setPosZ(POS_Z_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case ArmureriewebPackage.SCENE_WEB_GL__URL_MODELE:
				return URL_MODELE_EDEFAULT == null ? urlModele != null : !URL_MODELE_EDEFAULT.equals(urlModele);
			case ArmureriewebPackage.SCENE_WEB_GL__FORMAT_WEB:
				return FORMAT_WEB_EDEFAULT == null ? formatWeb != null : !FORMAT_WEB_EDEFAULT.equals(formatWeb);
			case ArmureriewebPackage.SCENE_WEB_GL__ECHELLE:
				return echelle != ECHELLE_EDEFAULT;
			case ArmureriewebPackage.SCENE_WEB_GL__POS_X:
				return posX != POS_X_EDEFAULT;
			case ArmureriewebPackage.SCENE_WEB_GL__POS_Y:
				return posY != POS_Y_EDEFAULT;
			case ArmureriewebPackage.SCENE_WEB_GL__POS_Z:
				return posZ != POS_Z_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (urlModele: ");
		result.append(urlModele);
		result.append(", formatWeb: ");
		result.append(formatWeb);
		result.append(", echelle: ");
		result.append(echelle);
		result.append(", posX: ");
		result.append(posX);
		result.append(", posY: ");
		result.append(posY);
		result.append(", posZ: ");
		result.append(posZ);
		result.append(')');
		return result.toString();
	}

} //SceneWebGLImpl
