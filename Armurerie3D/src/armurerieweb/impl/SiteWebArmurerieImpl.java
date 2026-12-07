/**
 */
package armurerieweb.impl;

import armurerieweb.ArmureriewebPackage;
import armurerieweb.MenuItem;
import armurerieweb.PageDetailArme;
import armurerieweb.SiteWebArmurerie;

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
 * An implementation of the model object '<em><b>Site Web Armurerie</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link armurerieweb.impl.SiteWebArmurerieImpl#getTitreSite <em>Titre Site</em>}</li>
 *   <li>{@link armurerieweb.impl.SiteWebArmurerieImpl#getNbTotalArmes <em>Nb Total Armes</em>}</li>
 *   <li>{@link armurerieweb.impl.SiteWebArmurerieImpl#getCategoriesMenu <em>Categories Menu</em>}</li>
 *   <li>{@link armurerieweb.impl.SiteWebArmurerieImpl#getPagesArmes <em>Pages Armes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SiteWebArmurerieImpl extends MinimalEObjectImpl.Container implements SiteWebArmurerie {
	/**
	 * The default value of the '{@link #getTitreSite() <em>Titre Site</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitreSite()
	 * @generated
	 * @ordered
	 */
	protected static final String TITRE_SITE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTitreSite() <em>Titre Site</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitreSite()
	 * @generated
	 * @ordered
	 */
	protected String titreSite = TITRE_SITE_EDEFAULT;

	/**
	 * The default value of the '{@link #getNbTotalArmes() <em>Nb Total Armes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNbTotalArmes()
	 * @generated
	 * @ordered
	 */
	protected static final int NB_TOTAL_ARMES_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getNbTotalArmes() <em>Nb Total Armes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNbTotalArmes()
	 * @generated
	 * @ordered
	 */
	protected int nbTotalArmes = NB_TOTAL_ARMES_EDEFAULT;

	/**
	 * The cached value of the '{@link #getCategoriesMenu() <em>Categories Menu</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCategoriesMenu()
	 * @generated
	 * @ordered
	 */
	protected EList<MenuItem> categoriesMenu;

	/**
	 * The cached value of the '{@link #getPagesArmes() <em>Pages Armes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPagesArmes()
	 * @generated
	 * @ordered
	 */
	protected EList<PageDetailArme> pagesArmes;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SiteWebArmurerieImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ArmureriewebPackage.Literals.SITE_WEB_ARMURERIE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTitreSite() {
		return titreSite;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTitreSite(String newTitreSite) {
		String oldTitreSite = titreSite;
		titreSite = newTitreSite;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.SITE_WEB_ARMURERIE__TITRE_SITE, oldTitreSite, titreSite));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getNbTotalArmes() {
		return nbTotalArmes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNbTotalArmes(int newNbTotalArmes) {
		int oldNbTotalArmes = nbTotalArmes;
		nbTotalArmes = newNbTotalArmes;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ArmureriewebPackage.SITE_WEB_ARMURERIE__NB_TOTAL_ARMES, oldNbTotalArmes, nbTotalArmes));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<MenuItem> getCategoriesMenu() {
		if (categoriesMenu == null) {
			categoriesMenu = new EObjectContainmentEList<MenuItem>(MenuItem.class, this, ArmureriewebPackage.SITE_WEB_ARMURERIE__CATEGORIES_MENU);
		}
		return categoriesMenu;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<PageDetailArme> getPagesArmes() {
		if (pagesArmes == null) {
			pagesArmes = new EObjectContainmentEList<PageDetailArme>(PageDetailArme.class, this, ArmureriewebPackage.SITE_WEB_ARMURERIE__PAGES_ARMES);
		}
		return pagesArmes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__CATEGORIES_MENU:
				return ((InternalEList<?>)getCategoriesMenu()).basicRemove(otherEnd, msgs);
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__PAGES_ARMES:
				return ((InternalEList<?>)getPagesArmes()).basicRemove(otherEnd, msgs);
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
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__TITRE_SITE:
				return getTitreSite();
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__NB_TOTAL_ARMES:
				return getNbTotalArmes();
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__CATEGORIES_MENU:
				return getCategoriesMenu();
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__PAGES_ARMES:
				return getPagesArmes();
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
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__TITRE_SITE:
				setTitreSite((String)newValue);
				return;
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__NB_TOTAL_ARMES:
				setNbTotalArmes((Integer)newValue);
				return;
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__CATEGORIES_MENU:
				getCategoriesMenu().clear();
				getCategoriesMenu().addAll((Collection<? extends MenuItem>)newValue);
				return;
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__PAGES_ARMES:
				getPagesArmes().clear();
				getPagesArmes().addAll((Collection<? extends PageDetailArme>)newValue);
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
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__TITRE_SITE:
				setTitreSite(TITRE_SITE_EDEFAULT);
				return;
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__NB_TOTAL_ARMES:
				setNbTotalArmes(NB_TOTAL_ARMES_EDEFAULT);
				return;
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__CATEGORIES_MENU:
				getCategoriesMenu().clear();
				return;
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__PAGES_ARMES:
				getPagesArmes().clear();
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
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__TITRE_SITE:
				return TITRE_SITE_EDEFAULT == null ? titreSite != null : !TITRE_SITE_EDEFAULT.equals(titreSite);
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__NB_TOTAL_ARMES:
				return nbTotalArmes != NB_TOTAL_ARMES_EDEFAULT;
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__CATEGORIES_MENU:
				return categoriesMenu != null && !categoriesMenu.isEmpty();
			case ArmureriewebPackage.SITE_WEB_ARMURERIE__PAGES_ARMES:
				return pagesArmes != null && !pagesArmes.isEmpty();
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
		result.append(" (titreSite: ");
		result.append(titreSite);
		result.append(", nbTotalArmes: ");
		result.append(nbTotalArmes);
		result.append(')');
		return result.toString();
	}

} //SiteWebArmurerieImpl
