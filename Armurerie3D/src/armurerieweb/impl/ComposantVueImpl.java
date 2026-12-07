/**
 */
package armurerieweb.impl;

import armurerieweb.ArmureriewebPackage;
import armurerieweb.ComposantVue;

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
 * An implementation of the model object '<em><b>Composant Vue</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link armurerieweb.impl.ComposantVueImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link armurerieweb.impl.ComposantVueImpl#getMateriau <em>Materiau</em>}</li>
 *   <li>{@link armurerieweb.impl.ComposantVueImpl#getPoidsGrammes <em>Poids Grammes</em>}</li>
 *   <li>{@link armurerieweb.impl.ComposantVueImpl#getDescription <em>Description</em>}</li>
 *   <li>{@link armurerieweb.impl.ComposantVueImpl#getNiveauProfondeur <em>Niveau Profondeur</em>}</li>
 *   <li>{@link armurerieweb.impl.ComposantVueImpl#isASousComposants <em>ASous Composants</em>}</li>
 *   <li>{@link armurerieweb.impl.ComposantVueImpl#getUrlModeleSpecifique <em>Url Modele Specifique</em>}</li>
 *   <li>{@link armurerieweb.impl.ComposantVueImpl#getSousPieces <em>Sous Pieces</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComposantVueImpl extends MinimalEObjectImpl.Container implements ComposantVue {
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
	 * The default value of the '{@link #getNiveauProfondeur() <em>Niveau Profondeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNiveauProfondeur()
	 * @generated
	 * @ordered
	 */
	protected static final int NIVEAU_PROFONDEUR_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getNiveauProfondeur() <em>Niveau Profondeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNiveauProfondeur()
	 * @generated
	 * @ordered
	 */
	protected int niveauProfondeur = NIVEAU_PROFONDEUR_EDEFAULT;

	/**
	 * The default value of the '{@link #isASousComposants() <em>ASous Composants</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isASousComposants()
	 * @generated
	 * @ordered
	 */
	protected static final boolean ASOUS_COMPOSANTS_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isASousComposants() <em>ASous Composants</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isASousComposants()
	 * @generated
	 * @ordered
	 */
	protected boolean aSousComposants = ASOUS_COMPOSANTS_EDEFAULT;

	/**
	 * The default value of the '{@link #getUrlModeleSpecifique() <em>Url Modele Specifique</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUrlModeleSpecifique()
	 * @generated
	 * @ordered
	 */
	protected static final String URL_MODELE_SPECIFIQUE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getUrlModeleSpecifique() <em>Url Modele Specifique</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUrlModeleSpecifique()
	 * @generated
	 * @ordered
	 */
	protected String urlModeleSpecifique = URL_MODELE_SPECIFIQUE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getSousPieces() <em>Sous Pieces</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSousPieces()
	 * @generated
	 * @ordered
	 */
	protected EList<ComposantVue> sousPieces;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComposantVueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ArmureriewebPackage.Literals.COMPOSANT_VUE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.COMPOSANT_VUE__NOM, oldNom, nom));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.COMPOSANT_VUE__MATERIAU, oldMateriau, materiau));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.COMPOSANT_VUE__POIDS_GRAMMES, oldPoidsGrammes, poidsGrammes));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.COMPOSANT_VUE__DESCRIPTION, oldDescription, description));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getNiveauProfondeur() {
		return niveauProfondeur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNiveauProfondeur(int newNiveauProfondeur) {
		int oldNiveauProfondeur = niveauProfondeur;
		niveauProfondeur = newNiveauProfondeur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.COMPOSANT_VUE__NIVEAU_PROFONDEUR, oldNiveauProfondeur, niveauProfondeur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isASousComposants() {
		return aSousComposants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setASousComposants(boolean newASousComposants) {
		boolean oldASousComposants = aSousComposants;
		aSousComposants = newASousComposants;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.COMPOSANT_VUE__ASOUS_COMPOSANTS, oldASousComposants, aSousComposants));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getUrlModeleSpecifique() {
		return urlModeleSpecifique;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setUrlModeleSpecifique(String newUrlModeleSpecifique) {
		String oldUrlModeleSpecifique = urlModeleSpecifique;
		urlModeleSpecifique = newUrlModeleSpecifique;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.COMPOSANT_VUE__URL_MODELE_SPECIFIQUE, oldUrlModeleSpecifique, urlModeleSpecifique));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ComposantVue> getSousPieces() {
		if (sousPieces == null) {
			sousPieces = new EObjectContainmentEList<ComposantVue>(ComposantVue.class, this, ArmureriewebPackage.COMPOSANT_VUE__SOUS_PIECES);
		}
		return sousPieces;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ArmureriewebPackage.COMPOSANT_VUE__SOUS_PIECES:
				return ((InternalEList<?>)getSousPieces()).basicRemove(otherEnd, msgs);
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
			case ArmureriewebPackage.COMPOSANT_VUE__NOM:
				return getNom();
			case ArmureriewebPackage.COMPOSANT_VUE__MATERIAU:
				return getMateriau();
			case ArmureriewebPackage.COMPOSANT_VUE__POIDS_GRAMMES:
				return getPoidsGrammes();
			case ArmureriewebPackage.COMPOSANT_VUE__DESCRIPTION:
				return getDescription();
			case ArmureriewebPackage.COMPOSANT_VUE__NIVEAU_PROFONDEUR:
				return getNiveauProfondeur();
			case ArmureriewebPackage.COMPOSANT_VUE__ASOUS_COMPOSANTS:
				return isASousComposants();
			case ArmureriewebPackage.COMPOSANT_VUE__URL_MODELE_SPECIFIQUE:
				return getUrlModeleSpecifique();
			case ArmureriewebPackage.COMPOSANT_VUE__SOUS_PIECES:
				return getSousPieces();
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
			case ArmureriewebPackage.COMPOSANT_VUE__NOM:
				setNom((String)newValue);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__MATERIAU:
				setMateriau((String)newValue);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__POIDS_GRAMMES:
				setPoidsGrammes((Integer)newValue);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__DESCRIPTION:
				setDescription((String)newValue);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__NIVEAU_PROFONDEUR:
				setNiveauProfondeur((Integer)newValue);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__ASOUS_COMPOSANTS:
				setASousComposants((Boolean)newValue);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__URL_MODELE_SPECIFIQUE:
				setUrlModeleSpecifique((String)newValue);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__SOUS_PIECES:
				getSousPieces().clear();
				getSousPieces().addAll((Collection<? extends ComposantVue>)newValue);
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
			case ArmureriewebPackage.COMPOSANT_VUE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__MATERIAU:
				setMateriau(MATERIAU_EDEFAULT);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__POIDS_GRAMMES:
				setPoidsGrammes(POIDS_GRAMMES_EDEFAULT);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__DESCRIPTION:
				setDescription(DESCRIPTION_EDEFAULT);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__NIVEAU_PROFONDEUR:
				setNiveauProfondeur(NIVEAU_PROFONDEUR_EDEFAULT);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__ASOUS_COMPOSANTS:
				setASousComposants(ASOUS_COMPOSANTS_EDEFAULT);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__URL_MODELE_SPECIFIQUE:
				setUrlModeleSpecifique(URL_MODELE_SPECIFIQUE_EDEFAULT);
				return;
			case ArmureriewebPackage.COMPOSANT_VUE__SOUS_PIECES:
				getSousPieces().clear();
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
			case ArmureriewebPackage.COMPOSANT_VUE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case ArmureriewebPackage.COMPOSANT_VUE__MATERIAU:
				return MATERIAU_EDEFAULT == null ? materiau != null : !MATERIAU_EDEFAULT.equals(materiau);
			case ArmureriewebPackage.COMPOSANT_VUE__POIDS_GRAMMES:
				return poidsGrammes != POIDS_GRAMMES_EDEFAULT;
			case ArmureriewebPackage.COMPOSANT_VUE__DESCRIPTION:
				return DESCRIPTION_EDEFAULT == null ? description != null : !DESCRIPTION_EDEFAULT.equals(description);
			case ArmureriewebPackage.COMPOSANT_VUE__NIVEAU_PROFONDEUR:
				return niveauProfondeur != NIVEAU_PROFONDEUR_EDEFAULT;
			case ArmureriewebPackage.COMPOSANT_VUE__ASOUS_COMPOSANTS:
				return aSousComposants != ASOUS_COMPOSANTS_EDEFAULT;
			case ArmureriewebPackage.COMPOSANT_VUE__URL_MODELE_SPECIFIQUE:
				return URL_MODELE_SPECIFIQUE_EDEFAULT == null ? urlModeleSpecifique != null : !URL_MODELE_SPECIFIQUE_EDEFAULT.equals(urlModeleSpecifique);
			case ArmureriewebPackage.COMPOSANT_VUE__SOUS_PIECES:
				return sousPieces != null && !sousPieces.isEmpty();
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
		result.append(", niveauProfondeur: ");
		result.append(niveauProfondeur);
		result.append(", aSousComposants: ");
		result.append(aSousComposants);
		result.append(", urlModeleSpecifique: ");
		result.append(urlModeleSpecifique);
		result.append(')');
		return result.toString();
	}

} //ComposantVueImpl
