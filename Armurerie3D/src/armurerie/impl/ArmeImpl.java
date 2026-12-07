/**
 */
package armurerie.impl;

import armurerie.Arme;
import armurerie.ArmureriePackage;
import armurerie.Categorie;
import armurerie.Composant;
import armurerie.Modele3D;
import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Arme</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link armurerie.impl.ArmeImpl#getId <em>Id</em>}</li>
 *   <li>{@link armurerie.impl.ArmeImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link armurerie.impl.ArmeImpl#getCalibre <em>Calibre</em>}</li>
 *   <li>{@link armurerie.impl.ArmeImpl#getFabricant <em>Fabricant</em>}</li>
 *   <li>{@link armurerie.impl.ArmeImpl#getPaysOrigine <em>Pays Origine</em>}</li>
 *   <li>{@link armurerie.impl.ArmeImpl#getDescription <em>Description</em>}</li>
 *   <li>{@link armurerie.impl.ArmeImpl#getCategorie <em>Categorie</em>}</li>
 *   <li>{@link armurerie.impl.ArmeImpl#getComposants <em>Composants</em>}</li>
 *   <li>{@link armurerie.impl.ArmeImpl#getModele3D <em>Modele3 D</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ArmeImpl extends MinimalEObjectImpl.Container implements Arme {
	/**
	 * The default value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected static final String ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected String id = ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected static final String NOM_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected String nom = NOM_EDEFAULT;

	/**
	 * The default value of the '{@link #getCalibre() <em>Calibre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCalibre()
	 * @generated
	 * @ordered
	 */
	protected static final String CALIBRE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCalibre() <em>Calibre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCalibre()
	 * @generated
	 * @ordered
	 */
	protected String calibre = CALIBRE_EDEFAULT;

	/**
	 * The default value of the '{@link #getFabricant() <em>Fabricant</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFabricant()
	 * @generated
	 * @ordered
	 */
	protected static final String FABRICANT_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getFabricant() <em>Fabricant</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFabricant()
	 * @generated
	 * @ordered
	 */
	protected String fabricant = FABRICANT_EDEFAULT;

	/**
	 * The default value of the '{@link #getPaysOrigine() <em>Pays Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPaysOrigine()
	 * @generated
	 * @ordered
	 */
	protected static final String PAYS_ORIGINE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getPaysOrigine() <em>Pays Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPaysOrigine()
	 * @generated
	 * @ordered
	 */
	protected String paysOrigine = PAYS_ORIGINE_EDEFAULT;

	/**
	 * The default value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected static final String DESCRIPTION_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected String description = DESCRIPTION_EDEFAULT;

	/**
	 * The cached value of the '{@link #getCategorie() <em>Categorie</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCategorie()
	 * @generated
	 * @ordered
	 */
	protected Categorie categorie;

	/**
	 * The cached value of the '{@link #getComposants() <em>Composants</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComposants()
	 * @generated
	 * @ordered
	 */
	protected EList<Composant> composants;

	/**
	 * The cached value of the '{@link #getModele3D() <em>Modele3 D</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getModele3D()
	 * @generated
	 * @ordered
	 */
	protected Modele3D modele3D;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ArmeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ArmureriePackage.Literals.ARME;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getId() {
		return id;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setId(String newId) {
		String oldId = id;
		id = newId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.ARME__ID, oldId, id));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getNom() {
		return nom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNom(String newNom) {
		String oldNom = nom;
		nom = newNom;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.ARME__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCalibre() {
		return calibre;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCalibre(String newCalibre) {
		String oldCalibre = calibre;
		calibre = newCalibre;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.ARME__CALIBRE, oldCalibre, calibre));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getFabricant() {
		return fabricant;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFabricant(String newFabricant) {
		String oldFabricant = fabricant;
		fabricant = newFabricant;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.ARME__FABRICANT, oldFabricant, fabricant));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getPaysOrigine() {
		return paysOrigine;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPaysOrigine(String newPaysOrigine) {
		String oldPaysOrigine = paysOrigine;
		paysOrigine = newPaysOrigine;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.ARME__PAYS_ORIGINE, oldPaysOrigine, paysOrigine));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getDescription() {
		return description;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDescription(String newDescription) {
		String oldDescription = description;
		description = newDescription;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.ARME__DESCRIPTION, oldDescription, description));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Categorie getCategorie() {
		if (categorie != null && categorie.eIsProxy()) {
			InternalEObject oldCategorie = (InternalEObject)categorie;
			categorie = (Categorie)eResolveProxy(oldCategorie);
			if (categorie != oldCategorie) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ArmureriePackage.ARME__CATEGORIE, oldCategorie, categorie));
			}
		}
		return categorie;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Categorie basicGetCategorie() {
		return categorie;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCategorie(Categorie newCategorie, NotificationChain msgs) {
		Categorie oldCategorie = categorie;
		categorie = newCategorie;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, ArmureriePackage.ARME__CATEGORIE, oldCategorie, newCategorie);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCategorie(Categorie newCategorie) {
		if (newCategorie != categorie) {
			NotificationChain msgs = null;
			if (categorie != null)
				msgs = ((InternalEObject)categorie).eInverseRemove(this, ArmureriePackage.CATEGORIE__ARMES, Categorie.class, msgs);
			if (newCategorie != null)
				msgs = ((InternalEObject)newCategorie).eInverseAdd(this, ArmureriePackage.CATEGORIE__ARMES, Categorie.class, msgs);
			msgs = basicSetCategorie(newCategorie, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.ARME__CATEGORIE, newCategorie, newCategorie));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Composant> getComposants() {
		if (composants == null) {
			composants = new EObjectContainmentEList<Composant>(Composant.class, this, ArmureriePackage.ARME__COMPOSANTS);
		}
		return composants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Modele3D getModele3D() {
		return modele3D;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetModele3D(Modele3D newModele3D, NotificationChain msgs) {
		Modele3D oldModele3D = modele3D;
		modele3D = newModele3D;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, ArmureriePackage.ARME__MODELE3_D, oldModele3D, newModele3D);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setModele3D(Modele3D newModele3D) {
		if (newModele3D != modele3D) {
			NotificationChain msgs = null;
			if (modele3D != null)
				msgs = ((InternalEObject)modele3D).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - ArmureriePackage.ARME__MODELE3_D, null, msgs);
			if (newModele3D != null)
				msgs = ((InternalEObject)newModele3D).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - ArmureriePackage.ARME__MODELE3_D, null, msgs);
			msgs = basicSetModele3D(newModele3D, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.ARME__MODELE3_D, newModele3D, newModele3D));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ArmureriePackage.ARME__CATEGORIE:
				if (categorie != null)
					msgs = ((InternalEObject)categorie).eInverseRemove(this, ArmureriePackage.CATEGORIE__ARMES, Categorie.class, msgs);
				return basicSetCategorie((Categorie)otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ArmureriePackage.ARME__CATEGORIE:
				return basicSetCategorie(null, msgs);
			case ArmureriePackage.ARME__COMPOSANTS:
				return ((InternalEList<?>)getComposants()).basicRemove(otherEnd, msgs);
			case ArmureriePackage.ARME__MODELE3_D:
				return basicSetModele3D(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ArmureriePackage.ARME__ID:
				return getId();
			case ArmureriePackage.ARME__NOM:
				return getNom();
			case ArmureriePackage.ARME__CALIBRE:
				return getCalibre();
			case ArmureriePackage.ARME__FABRICANT:
				return getFabricant();
			case ArmureriePackage.ARME__PAYS_ORIGINE:
				return getPaysOrigine();
			case ArmureriePackage.ARME__DESCRIPTION:
				return getDescription();
			case ArmureriePackage.ARME__CATEGORIE:
				if (resolve) return getCategorie();
				return basicGetCategorie();
			case ArmureriePackage.ARME__COMPOSANTS:
				return getComposants();
			case ArmureriePackage.ARME__MODELE3_D:
				return getModele3D();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case ArmureriePackage.ARME__ID:
				setId((String)newValue);
				return;
			case ArmureriePackage.ARME__NOM:
				setNom((String)newValue);
				return;
			case ArmureriePackage.ARME__CALIBRE:
				setCalibre((String)newValue);
				return;
			case ArmureriePackage.ARME__FABRICANT:
				setFabricant((String)newValue);
				return;
			case ArmureriePackage.ARME__PAYS_ORIGINE:
				setPaysOrigine((String)newValue);
				return;
			case ArmureriePackage.ARME__DESCRIPTION:
				setDescription((String)newValue);
				return;
			case ArmureriePackage.ARME__CATEGORIE:
				setCategorie((Categorie)newValue);
				return;
			case ArmureriePackage.ARME__COMPOSANTS:
				getComposants().clear();
				getComposants().addAll((Collection<? extends Composant>)newValue);
				return;
			case ArmureriePackage.ARME__MODELE3_D:
				setModele3D((Modele3D)newValue);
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
			case ArmureriePackage.ARME__ID:
				setId(ID_EDEFAULT);
				return;
			case ArmureriePackage.ARME__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case ArmureriePackage.ARME__CALIBRE:
				setCalibre(CALIBRE_EDEFAULT);
				return;
			case ArmureriePackage.ARME__FABRICANT:
				setFabricant(FABRICANT_EDEFAULT);
				return;
			case ArmureriePackage.ARME__PAYS_ORIGINE:
				setPaysOrigine(PAYS_ORIGINE_EDEFAULT);
				return;
			case ArmureriePackage.ARME__DESCRIPTION:
				setDescription(DESCRIPTION_EDEFAULT);
				return;
			case ArmureriePackage.ARME__CATEGORIE:
				setCategorie((Categorie)null);
				return;
			case ArmureriePackage.ARME__COMPOSANTS:
				getComposants().clear();
				return;
			case ArmureriePackage.ARME__MODELE3_D:
				setModele3D((Modele3D)null);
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
			case ArmureriePackage.ARME__ID:
				return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
			case ArmureriePackage.ARME__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case ArmureriePackage.ARME__CALIBRE:
				return CALIBRE_EDEFAULT == null ? calibre != null : !CALIBRE_EDEFAULT.equals(calibre);
			case ArmureriePackage.ARME__FABRICANT:
				return FABRICANT_EDEFAULT == null ? fabricant != null : !FABRICANT_EDEFAULT.equals(fabricant);
			case ArmureriePackage.ARME__PAYS_ORIGINE:
				return PAYS_ORIGINE_EDEFAULT == null ? paysOrigine != null : !PAYS_ORIGINE_EDEFAULT.equals(paysOrigine);
			case ArmureriePackage.ARME__DESCRIPTION:
				return DESCRIPTION_EDEFAULT == null ? description != null : !DESCRIPTION_EDEFAULT.equals(description);
			case ArmureriePackage.ARME__CATEGORIE:
				return categorie != null;
			case ArmureriePackage.ARME__COMPOSANTS:
				return composants != null && !composants.isEmpty();
			case ArmureriePackage.ARME__MODELE3_D:
				return modele3D != null;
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
		result.append(" (id: ");
		result.append(id);
		result.append(", nom: ");
		result.append(nom);
		result.append(", calibre: ");
		result.append(calibre);
		result.append(", fabricant: ");
		result.append(fabricant);
		result.append(", paysOrigine: ");
		result.append(paysOrigine);
		result.append(", description: ");
		result.append(description);
		result.append(')');
		return result.toString();
	}

} //ArmeImpl
