/**
 */
package armurerieweb.impl;

import armurerieweb.ArmureriewebFactory;
import armurerieweb.ArmureriewebPackage;
import armurerieweb.ComposantVue;
import armurerieweb.MenuItem;
import armurerieweb.PageDetailArme;
import armurerieweb.SceneWebGL;
import armurerieweb.SiteWebArmurerie;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ArmureriewebPackageImpl extends EPackageImpl implements ArmureriewebPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass siteWebArmurerieEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass menuItemEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass pageDetailArmeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sceneWebGLEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass composantVueEClass = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see armurerieweb.ArmureriewebPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ArmureriewebPackageImpl() {
		super(eNS_URI, ArmureriewebFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link ArmureriewebPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ArmureriewebPackage init() {
		if (isInited) return (ArmureriewebPackage)EPackage.Registry.INSTANCE.getEPackage(ArmureriewebPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredArmureriewebPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ArmureriewebPackageImpl theArmureriewebPackage = registeredArmureriewebPackage instanceof ArmureriewebPackageImpl ? (ArmureriewebPackageImpl)registeredArmureriewebPackage : new ArmureriewebPackageImpl();

		isInited = true;

		// Create package meta-data objects
		theArmureriewebPackage.createPackageContents();

		// Initialize created meta-data
		theArmureriewebPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theArmureriewebPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ArmureriewebPackage.eNS_URI, theArmureriewebPackage);
		return theArmureriewebPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSiteWebArmurerie() {
		return siteWebArmurerieEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSiteWebArmurerie_TitreSite() {
		return (EAttribute)siteWebArmurerieEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSiteWebArmurerie_NbTotalArmes() {
		return (EAttribute)siteWebArmurerieEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSiteWebArmurerie_CategoriesMenu() {
		return (EReference)siteWebArmurerieEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSiteWebArmurerie_PagesArmes() {
		return (EReference)siteWebArmurerieEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMenuItem() {
		return menuItemEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMenuItem_Libelle() {
		return (EAttribute)menuItemEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMenuItem_Slug() {
		return (EAttribute)menuItemEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMenuItem_NbArmes() {
		return (EAttribute)menuItemEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMenuItem_Description() {
		return (EAttribute)menuItemEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getPageDetailArme() {
		return pageDetailArmeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPageDetailArme_Identifiant() {
		return (EAttribute)pageDetailArmeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPageDetailArme_Titre() {
		return (EAttribute)pageDetailArmeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPageDetailArme_SousTitre() {
		return (EAttribute)pageDetailArmeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPageDetailArme_NomCategorie() {
		return (EAttribute)pageDetailArmeEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPageDetailArme_SlugCategorie() {
		return (EAttribute)pageDetailArmeEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPageDetailArme_PaysOrigine() {
		return (EAttribute)pageDetailArmeEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPageDetailArme_Resume() {
		return (EAttribute)pageDetailArmeEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPageDetailArme_PoidsTotalGrammes() {
		return (EAttribute)pageDetailArmeEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPageDetailArme_NbComposants() {
		return (EAttribute)pageDetailArmeEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPageDetailArme_Scene3D() {
		return (EReference)pageDetailArmeEClass.getEStructuralFeatures().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPageDetailArme_FichesComposants() {
		return (EReference)pageDetailArmeEClass.getEStructuralFeatures().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSceneWebGL() {
		return sceneWebGLEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSceneWebGL_UrlModele() {
		return (EAttribute)sceneWebGLEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSceneWebGL_FormatWeb() {
		return (EAttribute)sceneWebGLEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSceneWebGL_Echelle() {
		return (EAttribute)sceneWebGLEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSceneWebGL_PosX() {
		return (EAttribute)sceneWebGLEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSceneWebGL_PosY() {
		return (EAttribute)sceneWebGLEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSceneWebGL_PosZ() {
		return (EAttribute)sceneWebGLEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getComposantVue() {
		return composantVueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComposantVue_Nom() {
		return (EAttribute)composantVueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComposantVue_Materiau() {
		return (EAttribute)composantVueEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComposantVue_PoidsGrammes() {
		return (EAttribute)composantVueEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComposantVue_Description() {
		return (EAttribute)composantVueEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComposantVue_NiveauProfondeur() {
		return (EAttribute)composantVueEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComposantVue_ASousComposants() {
		return (EAttribute)composantVueEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getComposantVue_UrlModeleSpecifique() {
		return (EAttribute)composantVueEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getComposantVue_SousPieces() {
		return (EReference)composantVueEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ArmureriewebFactory getArmureriewebFactory() {
		return (ArmureriewebFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		siteWebArmurerieEClass = createEClass(SITE_WEB_ARMURERIE);
		createEAttribute(siteWebArmurerieEClass, SITE_WEB_ARMURERIE__TITRE_SITE);
		createEAttribute(siteWebArmurerieEClass, SITE_WEB_ARMURERIE__NB_TOTAL_ARMES);
		createEReference(siteWebArmurerieEClass, SITE_WEB_ARMURERIE__CATEGORIES_MENU);
		createEReference(siteWebArmurerieEClass, SITE_WEB_ARMURERIE__PAGES_ARMES);

		menuItemEClass = createEClass(MENU_ITEM);
		createEAttribute(menuItemEClass, MENU_ITEM__LIBELLE);
		createEAttribute(menuItemEClass, MENU_ITEM__SLUG);
		createEAttribute(menuItemEClass, MENU_ITEM__NB_ARMES);
		createEAttribute(menuItemEClass, MENU_ITEM__DESCRIPTION);

		pageDetailArmeEClass = createEClass(PAGE_DETAIL_ARME);
		createEAttribute(pageDetailArmeEClass, PAGE_DETAIL_ARME__IDENTIFIANT);
		createEAttribute(pageDetailArmeEClass, PAGE_DETAIL_ARME__TITRE);
		createEAttribute(pageDetailArmeEClass, PAGE_DETAIL_ARME__SOUS_TITRE);
		createEAttribute(pageDetailArmeEClass, PAGE_DETAIL_ARME__NOM_CATEGORIE);
		createEAttribute(pageDetailArmeEClass, PAGE_DETAIL_ARME__SLUG_CATEGORIE);
		createEAttribute(pageDetailArmeEClass, PAGE_DETAIL_ARME__PAYS_ORIGINE);
		createEAttribute(pageDetailArmeEClass, PAGE_DETAIL_ARME__RESUME);
		createEAttribute(pageDetailArmeEClass, PAGE_DETAIL_ARME__POIDS_TOTAL_GRAMMES);
		createEAttribute(pageDetailArmeEClass, PAGE_DETAIL_ARME__NB_COMPOSANTS);
		createEReference(pageDetailArmeEClass, PAGE_DETAIL_ARME__SCENE3_D);
		createEReference(pageDetailArmeEClass, PAGE_DETAIL_ARME__FICHES_COMPOSANTS);

		sceneWebGLEClass = createEClass(SCENE_WEB_GL);
		createEAttribute(sceneWebGLEClass, SCENE_WEB_GL__URL_MODELE);
		createEAttribute(sceneWebGLEClass, SCENE_WEB_GL__FORMAT_WEB);
		createEAttribute(sceneWebGLEClass, SCENE_WEB_GL__ECHELLE);
		createEAttribute(sceneWebGLEClass, SCENE_WEB_GL__POS_X);
		createEAttribute(sceneWebGLEClass, SCENE_WEB_GL__POS_Y);
		createEAttribute(sceneWebGLEClass, SCENE_WEB_GL__POS_Z);

		composantVueEClass = createEClass(COMPOSANT_VUE);
		createEAttribute(composantVueEClass, COMPOSANT_VUE__NOM);
		createEAttribute(composantVueEClass, COMPOSANT_VUE__MATERIAU);
		createEAttribute(composantVueEClass, COMPOSANT_VUE__POIDS_GRAMMES);
		createEAttribute(composantVueEClass, COMPOSANT_VUE__DESCRIPTION);
		createEAttribute(composantVueEClass, COMPOSANT_VUE__NIVEAU_PROFONDEUR);
		createEAttribute(composantVueEClass, COMPOSANT_VUE__ASOUS_COMPOSANTS);
		createEAttribute(composantVueEClass, COMPOSANT_VUE__URL_MODELE_SPECIFIQUE);
		createEReference(composantVueEClass, COMPOSANT_VUE__SOUS_PIECES);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes

		// Initialize classes, features, and operations; add parameters
		initEClass(siteWebArmurerieEClass, SiteWebArmurerie.class, "SiteWebArmurerie", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSiteWebArmurerie_TitreSite(), ecorePackage.getEString(), "titreSite", null, 1, 1, SiteWebArmurerie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSiteWebArmurerie_NbTotalArmes(), ecorePackage.getEInt(), "nbTotalArmes", null, 0, 1, SiteWebArmurerie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSiteWebArmurerie_CategoriesMenu(), this.getMenuItem(), null, "categoriesMenu", null, 0, -1, SiteWebArmurerie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSiteWebArmurerie_PagesArmes(), this.getPageDetailArme(), null, "pagesArmes", null, 0, -1, SiteWebArmurerie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(menuItemEClass, MenuItem.class, "MenuItem", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getMenuItem_Libelle(), ecorePackage.getEString(), "libelle", null, 1, 1, MenuItem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMenuItem_Slug(), ecorePackage.getEString(), "slug", null, 1, 1, MenuItem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMenuItem_NbArmes(), ecorePackage.getEInt(), "nbArmes", null, 0, 1, MenuItem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMenuItem_Description(), ecorePackage.getEString(), "description", null, 0, 1, MenuItem.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(pageDetailArmeEClass, PageDetailArme.class, "PageDetailArme", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPageDetailArme_Identifiant(), ecorePackage.getEString(), "identifiant", null, 1, 1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPageDetailArme_Titre(), ecorePackage.getEString(), "titre", null, 1, 1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPageDetailArme_SousTitre(), ecorePackage.getEString(), "sousTitre", null, 0, 1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPageDetailArme_NomCategorie(), ecorePackage.getEString(), "nomCategorie", null, 1, 1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPageDetailArme_SlugCategorie(), ecorePackage.getEString(), "slugCategorie", null, 1, 1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPageDetailArme_PaysOrigine(), ecorePackage.getEString(), "paysOrigine", null, 0, 1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPageDetailArme_Resume(), ecorePackage.getEString(), "resume", null, 0, 1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPageDetailArme_PoidsTotalGrammes(), ecorePackage.getEInt(), "poidsTotalGrammes", null, 0, 1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPageDetailArme_NbComposants(), ecorePackage.getEInt(), "nbComposants", null, 0, 1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPageDetailArme_Scene3D(), this.getSceneWebGL(), null, "scene3D", null, 1, 1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPageDetailArme_FichesComposants(), this.getComposantVue(), null, "fichesComposants", null, 0, -1, PageDetailArme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(sceneWebGLEClass, SceneWebGL.class, "SceneWebGL", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSceneWebGL_UrlModele(), ecorePackage.getEString(), "urlModele", null, 1, 1, SceneWebGL.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSceneWebGL_FormatWeb(), ecorePackage.getEString(), "formatWeb", null, 1, 1, SceneWebGL.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSceneWebGL_Echelle(), ecorePackage.getEDouble(), "echelle", null, 0, 1, SceneWebGL.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSceneWebGL_PosX(), ecorePackage.getEDouble(), "posX", null, 0, 1, SceneWebGL.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSceneWebGL_PosY(), ecorePackage.getEDouble(), "posY", null, 0, 1, SceneWebGL.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSceneWebGL_PosZ(), ecorePackage.getEDouble(), "posZ", null, 0, 1, SceneWebGL.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(composantVueEClass, ComposantVue.class, "ComposantVue", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getComposantVue_Nom(), ecorePackage.getEString(), "nom", null, 1, 1, ComposantVue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComposantVue_Materiau(), ecorePackage.getEString(), "materiau", null, 0, 1, ComposantVue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComposantVue_PoidsGrammes(), ecorePackage.getEInt(), "poidsGrammes", null, 0, 1, ComposantVue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComposantVue_Description(), ecorePackage.getEString(), "description", null, 0, 1, ComposantVue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComposantVue_NiveauProfondeur(), ecorePackage.getEInt(), "niveauProfondeur", null, 0, 1, ComposantVue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComposantVue_ASousComposants(), ecorePackage.getEBoolean(), "aSousComposants", null, 0, 1, ComposantVue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getComposantVue_UrlModeleSpecifique(), ecorePackage.getEString(), "urlModeleSpecifique", null, 0, 1, ComposantVue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getComposantVue_SousPieces(), this.getComposantVue(), null, "sousPieces", null, 0, -1, ComposantVue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Create resource
		createResource(eNS_URI);
	}

} //ArmureriewebPackageImpl
