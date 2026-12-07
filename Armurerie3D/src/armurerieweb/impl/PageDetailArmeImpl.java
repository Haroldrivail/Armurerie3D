/**
 */
package armurerieweb.impl;

import armurerieweb.ArmureriewebPackage;
import armurerieweb.ComposantVue;
import armurerieweb.PageDetailArme;
import armurerieweb.SceneWebGL;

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
 * An implementation of the model object '<em><b>Page Detail Arme</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getIdentifiant <em>Identifiant</em>}</li>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getTitre <em>Titre</em>}</li>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getSousTitre <em>Sous Titre</em>}</li>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getNomCategorie <em>Nom Categorie</em>}</li>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getSlugCategorie <em>Slug Categorie</em>}</li>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getPaysOrigine <em>Pays Origine</em>}</li>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getResume <em>Resume</em>}</li>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getPoidsTotalGrammes <em>Poids Total Grammes</em>}</li>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getNbComposants <em>Nb Composants</em>}</li>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getScene3D <em>Scene3 D</em>}</li>
 *   <li>{@link armurerieweb.impl.PageDetailArmeImpl#getFichesComposants <em>Fiches Composants</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PageDetailArmeImpl extends MinimalEObjectImpl.Container implements PageDetailArme {
	/**
	 * The default value of the '{@link #getIdentifiant() <em>Identifiant</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIdentifiant()
	 * @generated
	 * @ordered
	 */
	protected static final String IDENTIFIANT_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getIdentifiant() <em>Identifiant</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIdentifiant()
	 * @generated
	 * @ordered
	 */
	protected String identifiant = IDENTIFIANT_EDEFAULT;

	/**
	 * The default value of the '{@link #getTitre() <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitre()
	 * @generated
	 * @ordered
	 */
	protected static final String TITRE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTitre() <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitre()
	 * @generated
	 * @ordered
	 */
	protected String titre = TITRE_EDEFAULT;

	/**
	 * The default value of the '{@link #getSousTitre() <em>Sous Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSousTitre()
	 * @generated
	 * @ordered
	 */
	protected static final String SOUS_TITRE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getSousTitre() <em>Sous Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSousTitre()
	 * @generated
	 * @ordered
	 */
	protected String sousTitre = SOUS_TITRE_EDEFAULT;

	/**
	 * The default value of the '{@link #getNomCategorie() <em>Nom Categorie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNomCategorie()
	 * @generated
	 * @ordered
	 */
	protected static final String NOM_CATEGORIE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getNomCategorie() <em>Nom Categorie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNomCategorie()
	 * @generated
	 * @ordered
	 */
	protected String nomCategorie = NOM_CATEGORIE_EDEFAULT;

	/**
	 * The default value of the '{@link #getSlugCategorie() <em>Slug Categorie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSlugCategorie()
	 * @generated
	 * @ordered
	 */
	protected static final String SLUG_CATEGORIE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getSlugCategorie() <em>Slug Categorie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSlugCategorie()
	 * @generated
	 * @ordered
	 */
	protected String slugCategorie = SLUG_CATEGORIE_EDEFAULT;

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
	 * The default value of the '{@link #getResume() <em>Resume</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getResume()
	 * @generated
	 * @ordered
	 */
	protected static final String RESUME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getResume() <em>Resume</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getResume()
	 * @generated
	 * @ordered
	 */
	protected String resume = RESUME_EDEFAULT;

	/**
	 * The default value of the '{@link #getPoidsTotalGrammes() <em>Poids Total Grammes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPoidsTotalGrammes()
	 * @generated
	 * @ordered
	 */
	protected static final int POIDS_TOTAL_GRAMMES_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getPoidsTotalGrammes() <em>Poids Total Grammes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPoidsTotalGrammes()
	 * @generated
	 * @ordered
	 */
	protected int poidsTotalGrammes = POIDS_TOTAL_GRAMMES_EDEFAULT;

	/**
	 * The default value of the '{@link #getNbComposants() <em>Nb Composants</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNbComposants()
	 * @generated
	 * @ordered
	 */
	protected static final int NB_COMPOSANTS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getNbComposants() <em>Nb Composants</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNbComposants()
	 * @generated
	 * @ordered
	 */
	protected int nbComposants = NB_COMPOSANTS_EDEFAULT;

	/**
	 * The cached value of the '{@link #getScene3D() <em>Scene3 D</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScene3D()
	 * @generated
	 * @ordered
	 */
	protected SceneWebGL scene3D;

	/**
	 * The cached value of the '{@link #getFichesComposants() <em>Fiches Composants</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFichesComposants()
	 * @generated
	 * @ordered
	 */
	protected EList<ComposantVue> fichesComposants;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PageDetailArmeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ArmureriewebPackage.Literals.PAGE_DETAIL_ARME;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getIdentifiant() {
		return identifiant;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIdentifiant(String newIdentifiant) {
		String oldIdentifiant = identifiant;
		identifiant = newIdentifiant;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__IDENTIFIANT, oldIdentifiant, identifiant));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTitre() {
		return titre;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTitre(String newTitre) {
		String oldTitre = titre;
		titre = newTitre;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__TITRE, oldTitre, titre));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getSousTitre() {
		return sousTitre;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSousTitre(String newSousTitre) {
		String oldSousTitre = sousTitre;
		sousTitre = newSousTitre;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__SOUS_TITRE, oldSousTitre, sousTitre));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getNomCategorie() {
		return nomCategorie;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNomCategorie(String newNomCategorie) {
		String oldNomCategorie = nomCategorie;
		nomCategorie = newNomCategorie;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__NOM_CATEGORIE, oldNomCategorie, nomCategorie));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getSlugCategorie() {
		return slugCategorie;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSlugCategorie(String newSlugCategorie) {
		String oldSlugCategorie = slugCategorie;
		slugCategorie = newSlugCategorie;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__SLUG_CATEGORIE, oldSlugCategorie, slugCategorie));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__PAYS_ORIGINE, oldPaysOrigine, paysOrigine));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getResume() {
		return resume;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setResume(String newResume) {
		String oldResume = resume;
		resume = newResume;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__RESUME, oldResume, resume));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getPoidsTotalGrammes() {
		return poidsTotalGrammes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPoidsTotalGrammes(int newPoidsTotalGrammes) {
		int oldPoidsTotalGrammes = poidsTotalGrammes;
		poidsTotalGrammes = newPoidsTotalGrammes;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__POIDS_TOTAL_GRAMMES, oldPoidsTotalGrammes, poidsTotalGrammes));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getNbComposants() {
		return nbComposants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNbComposants(int newNbComposants) {
		int oldNbComposants = nbComposants;
		nbComposants = newNbComposants;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__NB_COMPOSANTS, oldNbComposants, nbComposants));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SceneWebGL getScene3D() {
		return scene3D;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetScene3D(SceneWebGL newScene3D, NotificationChain msgs) {
		SceneWebGL oldScene3D = scene3D;
		scene3D = newScene3D;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__SCENE3_D, oldScene3D, newScene3D);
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
	public void setScene3D(SceneWebGL newScene3D) {
		if (newScene3D != scene3D) {
			NotificationChain msgs = null;
			if (scene3D != null)
				msgs = ((InternalEObject)scene3D).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - ArmureriewebPackage.PAGE_DETAIL_ARME__SCENE3_D, null, msgs);
			if (newScene3D != null)
				msgs = ((InternalEObject)newScene3D).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - ArmureriewebPackage.PAGE_DETAIL_ARME__SCENE3_D, null, msgs);
			msgs = basicSetScene3D(newScene3D, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.PAGE_DETAIL_ARME__SCENE3_D, newScene3D, newScene3D));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ComposantVue> getFichesComposants() {
		if (fichesComposants == null) {
			fichesComposants = new EObjectContainmentEList<ComposantVue>(ComposantVue.class, this, ArmureriewebPackage.PAGE_DETAIL_ARME__FICHES_COMPOSANTS);
		}
		return fichesComposants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SCENE3_D:
				return basicSetScene3D(null, msgs);
			case ArmureriewebPackage.PAGE_DETAIL_ARME__FICHES_COMPOSANTS:
				return ((InternalEList<?>)getFichesComposants()).basicRemove(otherEnd, msgs);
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
			case ArmureriewebPackage.PAGE_DETAIL_ARME__IDENTIFIANT:
				return getIdentifiant();
			case ArmureriewebPackage.PAGE_DETAIL_ARME__TITRE:
				return getTitre();
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SOUS_TITRE:
				return getSousTitre();
			case ArmureriewebPackage.PAGE_DETAIL_ARME__NOM_CATEGORIE:
				return getNomCategorie();
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SLUG_CATEGORIE:
				return getSlugCategorie();
			case ArmureriewebPackage.PAGE_DETAIL_ARME__PAYS_ORIGINE:
				return getPaysOrigine();
			case ArmureriewebPackage.PAGE_DETAIL_ARME__RESUME:
				return getResume();
			case ArmureriewebPackage.PAGE_DETAIL_ARME__POIDS_TOTAL_GRAMMES:
				return getPoidsTotalGrammes();
			case ArmureriewebPackage.PAGE_DETAIL_ARME__NB_COMPOSANTS:
				return getNbComposants();
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SCENE3_D:
				return getScene3D();
			case ArmureriewebPackage.PAGE_DETAIL_ARME__FICHES_COMPOSANTS:
				return getFichesComposants();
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
			case ArmureriewebPackage.PAGE_DETAIL_ARME__IDENTIFIANT:
				setIdentifiant((String)newValue);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__TITRE:
				setTitre((String)newValue);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SOUS_TITRE:
				setSousTitre((String)newValue);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__NOM_CATEGORIE:
				setNomCategorie((String)newValue);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SLUG_CATEGORIE:
				setSlugCategorie((String)newValue);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__PAYS_ORIGINE:
				setPaysOrigine((String)newValue);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__RESUME:
				setResume((String)newValue);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__POIDS_TOTAL_GRAMMES:
				setPoidsTotalGrammes((Integer)newValue);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__NB_COMPOSANTS:
				setNbComposants((Integer)newValue);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SCENE3_D:
				setScene3D((SceneWebGL)newValue);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__FICHES_COMPOSANTS:
				getFichesComposants().clear();
				getFichesComposants().addAll((Collection<? extends ComposantVue>)newValue);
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
			case ArmureriewebPackage.PAGE_DETAIL_ARME__IDENTIFIANT:
				setIdentifiant(IDENTIFIANT_EDEFAULT);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__TITRE:
				setTitre(TITRE_EDEFAULT);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SOUS_TITRE:
				setSousTitre(SOUS_TITRE_EDEFAULT);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__NOM_CATEGORIE:
				setNomCategorie(NOM_CATEGORIE_EDEFAULT);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SLUG_CATEGORIE:
				setSlugCategorie(SLUG_CATEGORIE_EDEFAULT);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__PAYS_ORIGINE:
				setPaysOrigine(PAYS_ORIGINE_EDEFAULT);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__RESUME:
				setResume(RESUME_EDEFAULT);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__POIDS_TOTAL_GRAMMES:
				setPoidsTotalGrammes(POIDS_TOTAL_GRAMMES_EDEFAULT);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__NB_COMPOSANTS:
				setNbComposants(NB_COMPOSANTS_EDEFAULT);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SCENE3_D:
				setScene3D((SceneWebGL)null);
				return;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__FICHES_COMPOSANTS:
				getFichesComposants().clear();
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
			case ArmureriewebPackage.PAGE_DETAIL_ARME__IDENTIFIANT:
				return IDENTIFIANT_EDEFAULT == null ? identifiant != null : !IDENTIFIANT_EDEFAULT.equals(identifiant);
			case ArmureriewebPackage.PAGE_DETAIL_ARME__TITRE:
				return TITRE_EDEFAULT == null ? titre != null : !TITRE_EDEFAULT.equals(titre);
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SOUS_TITRE:
				return SOUS_TITRE_EDEFAULT == null ? sousTitre != null : !SOUS_TITRE_EDEFAULT.equals(sousTitre);
			case ArmureriewebPackage.PAGE_DETAIL_ARME__NOM_CATEGORIE:
				return NOM_CATEGORIE_EDEFAULT == null ? nomCategorie != null : !NOM_CATEGORIE_EDEFAULT.equals(nomCategorie);
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SLUG_CATEGORIE:
				return SLUG_CATEGORIE_EDEFAULT == null ? slugCategorie != null : !SLUG_CATEGORIE_EDEFAULT.equals(slugCategorie);
			case ArmureriewebPackage.PAGE_DETAIL_ARME__PAYS_ORIGINE:
				return PAYS_ORIGINE_EDEFAULT == null ? paysOrigine != null : !PAYS_ORIGINE_EDEFAULT.equals(paysOrigine);
			case ArmureriewebPackage.PAGE_DETAIL_ARME__RESUME:
				return RESUME_EDEFAULT == null ? resume != null : !RESUME_EDEFAULT.equals(resume);
			case ArmureriewebPackage.PAGE_DETAIL_ARME__POIDS_TOTAL_GRAMMES:
				return poidsTotalGrammes != POIDS_TOTAL_GRAMMES_EDEFAULT;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__NB_COMPOSANTS:
				return nbComposants != NB_COMPOSANTS_EDEFAULT;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__SCENE3_D:
				return scene3D != null;
			case ArmureriewebPackage.PAGE_DETAIL_ARME__FICHES_COMPOSANTS:
				return fichesComposants != null && !fichesComposants.isEmpty();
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
		result.append(" (identifiant: ");
		result.append(identifiant);
		result.append(", titre: ");
		result.append(titre);
		result.append(", sousTitre: ");
		result.append(sousTitre);
		result.append(", nomCategorie: ");
		result.append(nomCategorie);
		result.append(", slugCategorie: ");
		result.append(slugCategorie);
		result.append(", paysOrigine: ");
		result.append(paysOrigine);
		result.append(", resume: ");
		result.append(resume);
		result.append(", poidsTotalGrammes: ");
		result.append(poidsTotalGrammes);
		result.append(", nbComposants: ");
		result.append(nbComposants);
		result.append(')');
		return result.toString();
	}

} //PageDetailArmeImpl
