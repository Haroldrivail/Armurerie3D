/**
 */
package armurerie.impl;

import armurerie.ArmureriePackage;
import armurerie.FormatFichier3D;
import armurerie.Modele3D;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Modele3 D</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link armurerie.impl.Modele3DImpl#getCheminFichier <em>Chemin Fichier</em>}</li>
 *   <li>{@link armurerie.impl.Modele3DImpl#getFormat <em>Format</em>}</li>
 *   <li>{@link armurerie.impl.Modele3DImpl#getEchelle <em>Echelle</em>}</li>
 *   <li>{@link armurerie.impl.Modele3DImpl#getPositionX <em>Position X</em>}</li>
 *   <li>{@link armurerie.impl.Modele3DImpl#getPositionY <em>Position Y</em>}</li>
 *   <li>{@link armurerie.impl.Modele3DImpl#getPositionZ <em>Position Z</em>}</li>
 * </ul>
 *
 * @generated
 */
public class Modele3DImpl extends MinimalEObjectImpl.Container implements Modele3D {
	/**
	 * The default value of the '{@link #getCheminFichier() <em>Chemin Fichier</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCheminFichier()
	 * @generated
	 * @ordered
	 */
	protected static final String CHEMIN_FICHIER_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCheminFichier() <em>Chemin Fichier</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCheminFichier()
	 * @generated
	 * @ordered
	 */
	protected String cheminFichier = CHEMIN_FICHIER_EDEFAULT;

	/**
	 * The default value of the '{@link #getFormat() <em>Format</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFormat()
	 * @generated
	 * @ordered
	 */
	protected static final FormatFichier3D FORMAT_EDEFAULT = FormatFichier3D.GLTF;

	/**
	 * The cached value of the '{@link #getFormat() <em>Format</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFormat()
	 * @generated
	 * @ordered
	 */
	protected FormatFichier3D format = FORMAT_EDEFAULT;

	/**
	 * The default value of the '{@link #getEchelle() <em>Echelle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEchelle()
	 * @generated
	 * @ordered
	 */
	protected static final double ECHELLE_EDEFAULT = 1.0;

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
	 * The default value of the '{@link #getPositionX() <em>Position X</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPositionX()
	 * @generated
	 * @ordered
	 */
	protected static final double POSITION_X_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getPositionX() <em>Position X</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPositionX()
	 * @generated
	 * @ordered
	 */
	protected double positionX = POSITION_X_EDEFAULT;

	/**
	 * The default value of the '{@link #getPositionY() <em>Position Y</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPositionY()
	 * @generated
	 * @ordered
	 */
	protected static final double POSITION_Y_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getPositionY() <em>Position Y</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPositionY()
	 * @generated
	 * @ordered
	 */
	protected double positionY = POSITION_Y_EDEFAULT;

	/**
	 * The default value of the '{@link #getPositionZ() <em>Position Z</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPositionZ()
	 * @generated
	 * @ordered
	 */
	protected static final double POSITION_Z_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getPositionZ() <em>Position Z</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPositionZ()
	 * @generated
	 * @ordered
	 */
	protected double positionZ = POSITION_Z_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Modele3DImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ArmureriePackage.Literals.MODELE3_D;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCheminFichier() {
		return cheminFichier;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCheminFichier(String newCheminFichier) {
		String oldCheminFichier = cheminFichier;
		cheminFichier = newCheminFichier;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.MODELE3_D__CHEMIN_FICHIER, oldCheminFichier, cheminFichier));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FormatFichier3D getFormat() {
		return format;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFormat(FormatFichier3D newFormat) {
		FormatFichier3D oldFormat = format;
		format = newFormat == null ? FORMAT_EDEFAULT : newFormat;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.MODELE3_D__FORMAT, oldFormat, format));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.MODELE3_D__ECHELLE, oldEchelle, echelle));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPositionX() {
		return positionX;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPositionX(double newPositionX) {
		double oldPositionX = positionX;
		positionX = newPositionX;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.MODELE3_D__POSITION_X, oldPositionX, positionX));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPositionY() {
		return positionY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPositionY(double newPositionY) {
		double oldPositionY = positionY;
		positionY = newPositionY;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.MODELE3_D__POSITION_Y, oldPositionY, positionY));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPositionZ() {
		return positionZ;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPositionZ(double newPositionZ) {
		double oldPositionZ = positionZ;
		positionZ = newPositionZ;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.MODELE3_D__POSITION_Z, oldPositionZ, positionZ));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ArmureriePackage.MODELE3_D__CHEMIN_FICHIER:
				return getCheminFichier();
			case ArmureriePackage.MODELE3_D__FORMAT:
				return getFormat();
			case ArmureriePackage.MODELE3_D__ECHELLE:
				return getEchelle();
			case ArmureriePackage.MODELE3_D__POSITION_X:
				return getPositionX();
			case ArmureriePackage.MODELE3_D__POSITION_Y:
				return getPositionY();
			case ArmureriePackage.MODELE3_D__POSITION_Z:
				return getPositionZ();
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
			case ArmureriePackage.MODELE3_D__CHEMIN_FICHIER:
				setCheminFichier((String)newValue);
				return;
			case ArmureriePackage.MODELE3_D__FORMAT:
				setFormat((FormatFichier3D)newValue);
				return;
			case ArmureriePackage.MODELE3_D__ECHELLE:
				setEchelle((Double)newValue);
				return;
			case ArmureriePackage.MODELE3_D__POSITION_X:
				setPositionX((Double)newValue);
				return;
			case ArmureriePackage.MODELE3_D__POSITION_Y:
				setPositionY((Double)newValue);
				return;
			case ArmureriePackage.MODELE3_D__POSITION_Z:
				setPositionZ((Double)newValue);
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
			case ArmureriePackage.MODELE3_D__CHEMIN_FICHIER:
				setCheminFichier(CHEMIN_FICHIER_EDEFAULT);
				return;
			case ArmureriePackage.MODELE3_D__FORMAT:
				setFormat(FORMAT_EDEFAULT);
				return;
			case ArmureriePackage.MODELE3_D__ECHELLE:
				setEchelle(ECHELLE_EDEFAULT);
				return;
			case ArmureriePackage.MODELE3_D__POSITION_X:
				setPositionX(POSITION_X_EDEFAULT);
				return;
			case ArmureriePackage.MODELE3_D__POSITION_Y:
				setPositionY(POSITION_Y_EDEFAULT);
				return;
			case ArmureriePackage.MODELE3_D__POSITION_Z:
				setPositionZ(POSITION_Z_EDEFAULT);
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
			case ArmureriePackage.MODELE3_D__CHEMIN_FICHIER:
				return CHEMIN_FICHIER_EDEFAULT == null ? cheminFichier != null : !CHEMIN_FICHIER_EDEFAULT.equals(cheminFichier);
			case ArmureriePackage.MODELE3_D__FORMAT:
				return format != FORMAT_EDEFAULT;
			case ArmureriePackage.MODELE3_D__ECHELLE:
				return echelle != ECHELLE_EDEFAULT;
			case ArmureriePackage.MODELE3_D__POSITION_X:
				return positionX != POSITION_X_EDEFAULT;
			case ArmureriePackage.MODELE3_D__POSITION_Y:
				return positionY != POSITION_Y_EDEFAULT;
			case ArmureriePackage.MODELE3_D__POSITION_Z:
				return positionZ != POSITION_Z_EDEFAULT;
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
		result.append(" (cheminFichier: ");
		result.append(cheminFichier);
		result.append(", format: ");
		result.append(format);
		result.append(", echelle: ");
		result.append(echelle);
		result.append(", positionX: ");
		result.append(positionX);
		result.append(", positionY: ");
		result.append(positionY);
		result.append(", positionZ: ");
		result.append(positionZ);
		result.append(')');
		return result.toString();
	}

} //Modele3DImpl
