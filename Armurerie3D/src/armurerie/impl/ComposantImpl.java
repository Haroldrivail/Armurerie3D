/**
 */
package armurerie.impl;

import armurerie.ArmureriePackage;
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
 * An implementation of the model object '<em><b>Composant</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link armurerie.impl.ComposantImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link armurerie.impl.ComposantImpl#getMateriau <em>Materiau</em>}</li>
 *   <li>{@link armurerie.impl.ComposantImpl#getPoidsGrammes <em>Poids Grammes</em>}</li>
 *   <li>{@link armurerie.impl.ComposantImpl#getDescription <em>Description</em>}</li>
 *   <li>{@link armurerie.impl.ComposantImpl#getModele3D <em>Modele3 D</em>}</li>
 *   <li>{@link armurerie.impl.ComposantImpl#getSousComposants <em>Sous Composants</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComposantImpl extends MinimalEObjectImpl.Container implements Composant {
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
	 * The default value of the '{@link #getMateriau() <em>Materiau</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMateriau()
	 * @generated
	 * @ordered
	 */
	protected static final String MATERIAU_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMateriau() <em>Materiau</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMateriau()
	 * @generated
	 * @ordered
	 */
	protected String materiau = MATERIAU_EDEFAULT;

	/**
	 * The default value of the '{@link #getPoidsGrammes() <em>Poids Grammes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPoidsGrammes()
	 * @generated
	 * @ordered
	 */
	protected static final int POIDS_GRAMMES_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getPoidsGrammes() <em>Poids Grammes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPoidsGrammes()
	 * @generated
	 * @ordered
	 */
	protected int poidsGrammes = POIDS_GRAMMES_EDEFAULT;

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
	 * The cached value of the '{@link #getModele3D() <em>Modele3 D</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getModele3D()
	 * @generated
	 * @ordered
	 */
	protected Modele3D modele3D;

	/**
	 * The cached value of the '{@link #getSousComposants() <em>Sous Composants</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSousComposants()
	 * @generated
	 * @ordered
	 */
	protected EList<Composant> sousComposants;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComposantImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ArmureriePackage.Literals.COMPOSANT;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.COMPOSANT__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMateriau() {
		return materiau;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMateriau(String newMateriau) {
		String oldMateriau = materiau;
		materiau = newMateriau;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.COMPOSANT__MATERIAU, oldMateriau, materiau));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getPoidsGrammes() {
		return poidsGrammes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPoidsGrammes(int newPoidsGrammes) {
		int oldPoidsGrammes = poidsGrammes;
		poidsGrammes = newPoidsGrammes;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.COMPOSANT__POIDS_GRAMMES, oldPoidsGrammes, poidsGrammes));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.COMPOSANT__DESCRIPTION, oldDescription, description));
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
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, ArmureriePackage.COMPOSANT__MODELE3_D, oldModele3D, newModele3D);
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
				msgs = ((InternalEObject)modele3D).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - ArmureriePackage.COMPOSANT__MODELE3_D, null, msgs);
			if (newModele3D != null)
				msgs = ((InternalEObject)newModele3D).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - ArmureriePackage.COMPOSANT__MODELE3_D, null, msgs);
			msgs = basicSetModele3D(newModele3D, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriePackage.COMPOSANT__MODELE3_D, newModele3D, newModele3D));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Composant> getSousComposants() {
		if (sousComposants == null) {
			sousComposants = new EObjectContainmentEList<Composant>(Composant.class, this, ArmureriePackage.COMPOSANT__SOUS_COMPOSANTS);
		}
		return sousComposants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ArmureriePackage.COMPOSANT__MODELE3_D:
				return basicSetModele3D(null, msgs);
			case ArmureriePackage.COMPOSANT__SOUS_COMPOSANTS:
				return ((InternalEList<?>)getSousComposants()).basicRemove(otherEnd, msgs);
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
			case ArmureriePackage.COMPOSANT__NOM:
				return getNom();
			case ArmureriePackage.COMPOSANT__MATERIAU:
				return getMateriau();
			case ArmureriePackage.COMPOSANT__POIDS_GRAMMES:
				return getPoidsGrammes();
			case ArmureriePackage.COMPOSANT__DESCRIPTION:
				return getDescription();
			case ArmureriePackage.COMPOSANT__MODELE3_D:
				return getModele3D();
			case ArmureriePackage.COMPOSANT__SOUS_COMPOSANTS:
				return getSousComposants();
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
			case ArmureriePackage.COMPOSANT__NOM:
				setNom((String)newValue);
				return;
			case ArmureriePackage.COMPOSANT__MATERIAU:
				setMateriau((String)newValue);
				return;
			case ArmureriePackage.COMPOSANT__POIDS_GRAMMES:
				setPoidsGrammes((Integer)newValue);
				return;
			case ArmureriePackage.COMPOSANT__DESCRIPTION:
				setDescription((String)newValue);
				return;
			case ArmureriePackage.COMPOSANT__MODELE3_D:
				setModele3D((Modele3D)newValue);
				return;
			case ArmureriePackage.COMPOSANT__SOUS_COMPOSANTS:
				getSousComposants().clear();
				getSousComposants().addAll((Collection<? extends Composant>)newValue);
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
			case ArmureriePackage.COMPOSANT__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case ArmureriePackage.COMPOSANT__MATERIAU:
				setMateriau(MATERIAU_EDEFAULT);
				return;
			case ArmureriePackage.COMPOSANT__POIDS_GRAMMES:
				setPoidsGrammes(POIDS_GRAMMES_EDEFAULT);
				return;
			case ArmureriePackage.COMPOSANT__DESCRIPTION:
				setDescription(DESCRIPTION_EDEFAULT);
				return;
			case ArmureriePackage.COMPOSANT__MODELE3_D:
				setModele3D((Modele3D)null);
				return;
			case ArmureriePackage.COMPOSANT__SOUS_COMPOSANTS:
				getSousComposants().clear();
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
			case ArmureriePackage.COMPOSANT__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case ArmureriePackage.COMPOSANT__MATERIAU:
				return MATERIAU_EDEFAULT == null ? materiau != null : !MATERIAU_EDEFAULT.equals(materiau);
			case ArmureriePackage.COMPOSANT__POIDS_GRAMMES:
				return poidsGrammes != POIDS_GRAMMES_EDEFAULT;
			case ArmureriePackage.COMPOSANT__DESCRIPTION:
				return DESCRIPTION_EDEFAULT == null ? description != null : !DESCRIPTION_EDEFAULT.equals(description);
			case ArmureriePackage.COMPOSANT__MODELE3_D:
				return modele3D != null;
			case ArmureriePackage.COMPOSANT__SOUS_COMPOSANTS:
				return sousComposants != null && !sousComposants.isEmpty();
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
		result.append(" (nom: ");
		result.append(nom);
		result.append(", materiau: ");
		result.append(materiau);
		result.append(", poidsGrammes: ");
		result.append(poidsGrammes);
		result.append(", description: ");
		result.append(description);
		result.append(')');
		return result.toString();
	}

} //ComposantImpl
