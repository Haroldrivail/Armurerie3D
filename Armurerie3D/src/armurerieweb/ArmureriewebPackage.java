/**
 */
package armurerieweb;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see armurerieweb.ArmureriewebFactory
 * @model kind="package"
 * @generated
 */
public interface ArmureriewebPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "armurerieweb";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://fr.univ.armes3d/armurerieweb";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "armurerieweb";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ArmureriewebPackage eINSTANCE = armurerieweb.impl.ArmureriewebPackageImpl.init();

	/**
	 * The meta object id for the '{@link armurerieweb.impl.SiteWebArmurerieImpl <em>Site Web Armurerie</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerieweb.impl.SiteWebArmurerieImpl
	 * @see armurerieweb.impl.ArmureriewebPackageImpl#getSiteWebArmurerie()
	 * @generated
	 */
	int SITE_WEB_ARMURERIE = 0;

	/**
	 * The feature id for the '<em><b>Titre Site</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SITE_WEB_ARMURERIE__TITRE_SITE = 0;

	/**
	 * The feature id for the '<em><b>Nb Total Armes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SITE_WEB_ARMURERIE__NB_TOTAL_ARMES = 1;

	/**
	 * The feature id for the '<em><b>Categories Menu</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SITE_WEB_ARMURERIE__CATEGORIES_MENU = 2;

	/**
	 * The feature id for the '<em><b>Pages Armes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SITE_WEB_ARMURERIE__PAGES_ARMES = 3;

	/**
	 * The number of structural features of the '<em>Site Web Armurerie</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SITE_WEB_ARMURERIE_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Site Web Armurerie</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SITE_WEB_ARMURERIE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link armurerieweb.impl.MenuItemImpl <em>Menu Item</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerieweb.impl.MenuItemImpl
	 * @see armurerieweb.impl.ArmureriewebPackageImpl#getMenuItem()
	 * @generated
	 */
	int MENU_ITEM = 1;

	/**
	 * The feature id for the '<em><b>Libelle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MENU_ITEM__LIBELLE = 0;

	/**
	 * The feature id for the '<em><b>Slug</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MENU_ITEM__SLUG = 1;

	/**
	 * The feature id for the '<em><b>Nb Armes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MENU_ITEM__NB_ARMES = 2;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MENU_ITEM__DESCRIPTION = 3;

	/**
	 * The number of structural features of the '<em>Menu Item</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MENU_ITEM_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Menu Item</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MENU_ITEM_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link armurerieweb.impl.PageDetailArmeImpl <em>Page Detail Arme</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerieweb.impl.PageDetailArmeImpl
	 * @see armurerieweb.impl.ArmureriewebPackageImpl#getPageDetailArme()
	 * @generated
	 */
	int PAGE_DETAIL_ARME = 2;

	/**
	 * The feature id for the '<em><b>Identifiant</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__IDENTIFIANT = 0;

	/**
	 * The feature id for the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__TITRE = 1;

	/**
	 * The feature id for the '<em><b>Sous Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__SOUS_TITRE = 2;

	/**
	 * The feature id for the '<em><b>Nom Categorie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__NOM_CATEGORIE = 3;

	/**
	 * The feature id for the '<em><b>Slug Categorie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__SLUG_CATEGORIE = 4;

	/**
	 * The feature id for the '<em><b>Pays Origine</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__PAYS_ORIGINE = 5;

	/**
	 * The feature id for the '<em><b>Resume</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__RESUME = 6;

	/**
	 * The feature id for the '<em><b>Poids Total Grammes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__POIDS_TOTAL_GRAMMES = 7;

	/**
	 * The feature id for the '<em><b>Nb Composants</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__NB_COMPOSANTS = 8;

	/**
	 * The feature id for the '<em><b>Scene3 D</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__SCENE3_D = 9;

	/**
	 * The feature id for the '<em><b>Fiches Composants</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME__FICHES_COMPOSANTS = 10;

	/**
	 * The number of structural features of the '<em>Page Detail Arme</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME_FEATURE_COUNT = 11;

	/**
	 * The number of operations of the '<em>Page Detail Arme</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAGE_DETAIL_ARME_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link armurerieweb.impl.SceneWebGLImpl <em>Scene Web GL</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerieweb.impl.SceneWebGLImpl
	 * @see armurerieweb.impl.ArmureriewebPackageImpl#getSceneWebGL()
	 * @generated
	 */
	int SCENE_WEB_GL = 3;

	/**
	 * The feature id for the '<em><b>Url Modele</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCENE_WEB_GL__URL_MODELE = 0;

	/**
	 * The feature id for the '<em><b>Format Web</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCENE_WEB_GL__FORMAT_WEB = 1;

	/**
	 * The feature id for the '<em><b>Echelle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCENE_WEB_GL__ECHELLE = 2;

	/**
	 * The feature id for the '<em><b>Pos X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCENE_WEB_GL__POS_X = 3;

	/**
	 * The feature id for the '<em><b>Pos Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCENE_WEB_GL__POS_Y = 4;

	/**
	 * The feature id for the '<em><b>Pos Z</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCENE_WEB_GL__POS_Z = 5;

	/**
	 * The number of structural features of the '<em>Scene Web GL</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCENE_WEB_GL_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Scene Web GL</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCENE_WEB_GL_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link armurerieweb.impl.ComposantVueImpl <em>Composant Vue</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerieweb.impl.ComposantVueImpl
	 * @see armurerieweb.impl.ArmureriewebPackageImpl#getComposantVue()
	 * @generated
	 */
	int COMPOSANT_VUE = 4;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_VUE__NOM = 0;

	/**
	 * The feature id for the '<em><b>Materiau</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_VUE__MATERIAU = 1;

	/**
	 * The feature id for the '<em><b>Poids Grammes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_VUE__POIDS_GRAMMES = 2;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_VUE__DESCRIPTION = 3;

	/**
	 * The feature id for the '<em><b>Niveau Profondeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_VUE__NIVEAU_PROFONDEUR = 4;

	/**
	 * The feature id for the '<em><b>ASous Composants</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_VUE__ASOUS_COMPOSANTS = 5;

	/**
	 * The feature id for the '<em><b>Url Modele Specifique</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_VUE__URL_MODELE_SPECIFIQUE = 6;

	/**
	 * The feature id for the '<em><b>Sous Pieces</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_VUE__SOUS_PIECES = 7;

	/**
	 * The number of structural features of the '<em>Composant Vue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_VUE_FEATURE_COUNT = 8;

	/**
	 * The number of operations of the '<em>Composant Vue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_VUE_OPERATION_COUNT = 0;


	/**
	 * Returns the meta object for class '{@link armurerieweb.SiteWebArmurerie <em>Site Web Armurerie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Site Web Armurerie</em>'.
	 * @see armurerieweb.SiteWebArmurerie
	 * @generated
	 */
	EClass getSiteWebArmurerie();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.SiteWebArmurerie#getTitreSite <em>Titre Site</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Titre Site</em>'.
	 * @see armurerieweb.SiteWebArmurerie#getTitreSite()
	 * @see #getSiteWebArmurerie()
	 * @generated
	 */
	EAttribute getSiteWebArmurerie_TitreSite();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.SiteWebArmurerie#getNbTotalArmes <em>Nb Total Armes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nb Total Armes</em>'.
	 * @see armurerieweb.SiteWebArmurerie#getNbTotalArmes()
	 * @see #getSiteWebArmurerie()
	 * @generated
	 */
	EAttribute getSiteWebArmurerie_NbTotalArmes();

	/**
	 * Returns the meta object for the containment reference list '{@link armurerieweb.SiteWebArmurerie#getCategoriesMenu <em>Categories Menu</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Categories Menu</em>'.
	 * @see armurerieweb.SiteWebArmurerie#getCategoriesMenu()
	 * @see #getSiteWebArmurerie()
	 * @generated
	 */
	EReference getSiteWebArmurerie_CategoriesMenu();

	/**
	 * Returns the meta object for the containment reference list '{@link armurerieweb.SiteWebArmurerie#getPagesArmes <em>Pages Armes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Pages Armes</em>'.
	 * @see armurerieweb.SiteWebArmurerie#getPagesArmes()
	 * @see #getSiteWebArmurerie()
	 * @generated
	 */
	EReference getSiteWebArmurerie_PagesArmes();

	/**
	 * Returns the meta object for class '{@link armurerieweb.MenuItem <em>Menu Item</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Menu Item</em>'.
	 * @see armurerieweb.MenuItem
	 * @generated
	 */
	EClass getMenuItem();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.MenuItem#getLibelle <em>Libelle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Libelle</em>'.
	 * @see armurerieweb.MenuItem#getLibelle()
	 * @see #getMenuItem()
	 * @generated
	 */
	EAttribute getMenuItem_Libelle();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.MenuItem#getSlug <em>Slug</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Slug</em>'.
	 * @see armurerieweb.MenuItem#getSlug()
	 * @see #getMenuItem()
	 * @generated
	 */
	EAttribute getMenuItem_Slug();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.MenuItem#getNbArmes <em>Nb Armes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nb Armes</em>'.
	 * @see armurerieweb.MenuItem#getNbArmes()
	 * @see #getMenuItem()
	 * @generated
	 */
	EAttribute getMenuItem_NbArmes();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.MenuItem#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see armurerieweb.MenuItem#getDescription()
	 * @see #getMenuItem()
	 * @generated
	 */
	EAttribute getMenuItem_Description();

	/**
	 * Returns the meta object for class '{@link armurerieweb.PageDetailArme <em>Page Detail Arme</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Page Detail Arme</em>'.
	 * @see armurerieweb.PageDetailArme
	 * @generated
	 */
	EClass getPageDetailArme();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.PageDetailArme#getIdentifiant <em>Identifiant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Identifiant</em>'.
	 * @see armurerieweb.PageDetailArme#getIdentifiant()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EAttribute getPageDetailArme_Identifiant();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.PageDetailArme#getTitre <em>Titre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Titre</em>'.
	 * @see armurerieweb.PageDetailArme#getTitre()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EAttribute getPageDetailArme_Titre();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.PageDetailArme#getSousTitre <em>Sous Titre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Sous Titre</em>'.
	 * @see armurerieweb.PageDetailArme#getSousTitre()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EAttribute getPageDetailArme_SousTitre();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.PageDetailArme#getNomCategorie <em>Nom Categorie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom Categorie</em>'.
	 * @see armurerieweb.PageDetailArme#getNomCategorie()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EAttribute getPageDetailArme_NomCategorie();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.PageDetailArme#getSlugCategorie <em>Slug Categorie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Slug Categorie</em>'.
	 * @see armurerieweb.PageDetailArme#getSlugCategorie()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EAttribute getPageDetailArme_SlugCategorie();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.PageDetailArme#getPaysOrigine <em>Pays Origine</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pays Origine</em>'.
	 * @see armurerieweb.PageDetailArme#getPaysOrigine()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EAttribute getPageDetailArme_PaysOrigine();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.PageDetailArme#getResume <em>Resume</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Resume</em>'.
	 * @see armurerieweb.PageDetailArme#getResume()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EAttribute getPageDetailArme_Resume();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.PageDetailArme#getPoidsTotalGrammes <em>Poids Total Grammes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Poids Total Grammes</em>'.
	 * @see armurerieweb.PageDetailArme#getPoidsTotalGrammes()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EAttribute getPageDetailArme_PoidsTotalGrammes();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.PageDetailArme#getNbComposants <em>Nb Composants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nb Composants</em>'.
	 * @see armurerieweb.PageDetailArme#getNbComposants()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EAttribute getPageDetailArme_NbComposants();

	/**
	 * Returns the meta object for the containment reference '{@link armurerieweb.PageDetailArme#getScene3D <em>Scene3 D</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Scene3 D</em>'.
	 * @see armurerieweb.PageDetailArme#getScene3D()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EReference getPageDetailArme_Scene3D();

	/**
	 * Returns the meta object for the containment reference list '{@link armurerieweb.PageDetailArme#getFichesComposants <em>Fiches Composants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Fiches Composants</em>'.
	 * @see armurerieweb.PageDetailArme#getFichesComposants()
	 * @see #getPageDetailArme()
	 * @generated
	 */
	EReference getPageDetailArme_FichesComposants();

	/**
	 * Returns the meta object for class '{@link armurerieweb.SceneWebGL <em>Scene Web GL</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Scene Web GL</em>'.
	 * @see armurerieweb.SceneWebGL
	 * @generated
	 */
	EClass getSceneWebGL();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.SceneWebGL#getUrlModele <em>Url Modele</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Url Modele</em>'.
	 * @see armurerieweb.SceneWebGL#getUrlModele()
	 * @see #getSceneWebGL()
	 * @generated
	 */
	EAttribute getSceneWebGL_UrlModele();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.SceneWebGL#getFormatWeb <em>Format Web</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Format Web</em>'.
	 * @see armurerieweb.SceneWebGL#getFormatWeb()
	 * @see #getSceneWebGL()
	 * @generated
	 */
	EAttribute getSceneWebGL_FormatWeb();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.SceneWebGL#getEchelle <em>Echelle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Echelle</em>'.
	 * @see armurerieweb.SceneWebGL#getEchelle()
	 * @see #getSceneWebGL()
	 * @generated
	 */
	EAttribute getSceneWebGL_Echelle();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.SceneWebGL#getPosX <em>Pos X</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pos X</em>'.
	 * @see armurerieweb.SceneWebGL#getPosX()
	 * @see #getSceneWebGL()
	 * @generated
	 */
	EAttribute getSceneWebGL_PosX();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.SceneWebGL#getPosY <em>Pos Y</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pos Y</em>'.
	 * @see armurerieweb.SceneWebGL#getPosY()
	 * @see #getSceneWebGL()
	 * @generated
	 */
	EAttribute getSceneWebGL_PosY();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.SceneWebGL#getPosZ <em>Pos Z</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pos Z</em>'.
	 * @see armurerieweb.SceneWebGL#getPosZ()
	 * @see #getSceneWebGL()
	 * @generated
	 */
	EAttribute getSceneWebGL_PosZ();

	/**
	 * Returns the meta object for class '{@link armurerieweb.ComposantVue <em>Composant Vue</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Composant Vue</em>'.
	 * @see armurerieweb.ComposantVue
	 * @generated
	 */
	EClass getComposantVue();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.ComposantVue#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see armurerieweb.ComposantVue#getNom()
	 * @see #getComposantVue()
	 * @generated
	 */
	EAttribute getComposantVue_Nom();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.ComposantVue#getMateriau <em>Materiau</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Materiau</em>'.
	 * @see armurerieweb.ComposantVue#getMateriau()
	 * @see #getComposantVue()
	 * @generated
	 */
	EAttribute getComposantVue_Materiau();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.ComposantVue#getPoidsGrammes <em>Poids Grammes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Poids Grammes</em>'.
	 * @see armurerieweb.ComposantVue#getPoidsGrammes()
	 * @see #getComposantVue()
	 * @generated
	 */
	EAttribute getComposantVue_PoidsGrammes();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.ComposantVue#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see armurerieweb.ComposantVue#getDescription()
	 * @see #getComposantVue()
	 * @generated
	 */
	EAttribute getComposantVue_Description();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.ComposantVue#getNiveauProfondeur <em>Niveau Profondeur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Niveau Profondeur</em>'.
	 * @see armurerieweb.ComposantVue#getNiveauProfondeur()
	 * @see #getComposantVue()
	 * @generated
	 */
	EAttribute getComposantVue_NiveauProfondeur();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.ComposantVue#isASousComposants <em>ASous Composants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>ASous Composants</em>'.
	 * @see armurerieweb.ComposantVue#isASousComposants()
	 * @see #getComposantVue()
	 * @generated
	 */
	EAttribute getComposantVue_ASousComposants();

	/**
	 * Returns the meta object for the attribute '{@link armurerieweb.ComposantVue#getUrlModeleSpecifique <em>Url Modele Specifique</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Url Modele Specifique</em>'.
	 * @see armurerieweb.ComposantVue#getUrlModeleSpecifique()
	 * @see #getComposantVue()
	 * @generated
	 */
	EAttribute getComposantVue_UrlModeleSpecifique();

	/**
	 * Returns the meta object for the containment reference list '{@link armurerieweb.ComposantVue#getSousPieces <em>Sous Pieces</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sous Pieces</em>'.
	 * @see armurerieweb.ComposantVue#getSousPieces()
	 * @see #getComposantVue()
	 * @generated
	 */
	EReference getComposantVue_SousPieces();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ArmureriewebFactory getArmureriewebFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link armurerieweb.impl.SiteWebArmurerieImpl <em>Site Web Armurerie</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerieweb.impl.SiteWebArmurerieImpl
		 * @see armurerieweb.impl.ArmureriewebPackageImpl#getSiteWebArmurerie()
		 * @generated
		 */
		EClass SITE_WEB_ARMURERIE = eINSTANCE.getSiteWebArmurerie();

		/**
		 * The meta object literal for the '<em><b>Titre Site</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SITE_WEB_ARMURERIE__TITRE_SITE = eINSTANCE.getSiteWebArmurerie_TitreSite();

		/**
		 * The meta object literal for the '<em><b>Nb Total Armes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SITE_WEB_ARMURERIE__NB_TOTAL_ARMES = eINSTANCE.getSiteWebArmurerie_NbTotalArmes();

		/**
		 * The meta object literal for the '<em><b>Categories Menu</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SITE_WEB_ARMURERIE__CATEGORIES_MENU = eINSTANCE.getSiteWebArmurerie_CategoriesMenu();

		/**
		 * The meta object literal for the '<em><b>Pages Armes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SITE_WEB_ARMURERIE__PAGES_ARMES = eINSTANCE.getSiteWebArmurerie_PagesArmes();

		/**
		 * The meta object literal for the '{@link armurerieweb.impl.MenuItemImpl <em>Menu Item</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerieweb.impl.MenuItemImpl
		 * @see armurerieweb.impl.ArmureriewebPackageImpl#getMenuItem()
		 * @generated
		 */
		EClass MENU_ITEM = eINSTANCE.getMenuItem();

		/**
		 * The meta object literal for the '<em><b>Libelle</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MENU_ITEM__LIBELLE = eINSTANCE.getMenuItem_Libelle();

		/**
		 * The meta object literal for the '<em><b>Slug</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MENU_ITEM__SLUG = eINSTANCE.getMenuItem_Slug();

		/**
		 * The meta object literal for the '<em><b>Nb Armes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MENU_ITEM__NB_ARMES = eINSTANCE.getMenuItem_NbArmes();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MENU_ITEM__DESCRIPTION = eINSTANCE.getMenuItem_Description();

		/**
		 * The meta object literal for the '{@link armurerieweb.impl.PageDetailArmeImpl <em>Page Detail Arme</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerieweb.impl.PageDetailArmeImpl
		 * @see armurerieweb.impl.ArmureriewebPackageImpl#getPageDetailArme()
		 * @generated
		 */
		EClass PAGE_DETAIL_ARME = eINSTANCE.getPageDetailArme();

		/**
		 * The meta object literal for the '<em><b>Identifiant</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAGE_DETAIL_ARME__IDENTIFIANT = eINSTANCE.getPageDetailArme_Identifiant();

		/**
		 * The meta object literal for the '<em><b>Titre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAGE_DETAIL_ARME__TITRE = eINSTANCE.getPageDetailArme_Titre();

		/**
		 * The meta object literal for the '<em><b>Sous Titre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAGE_DETAIL_ARME__SOUS_TITRE = eINSTANCE.getPageDetailArme_SousTitre();

		/**
		 * The meta object literal for the '<em><b>Nom Categorie</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAGE_DETAIL_ARME__NOM_CATEGORIE = eINSTANCE.getPageDetailArme_NomCategorie();

		/**
		 * The meta object literal for the '<em><b>Slug Categorie</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAGE_DETAIL_ARME__SLUG_CATEGORIE = eINSTANCE.getPageDetailArme_SlugCategorie();

		/**
		 * The meta object literal for the '<em><b>Pays Origine</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAGE_DETAIL_ARME__PAYS_ORIGINE = eINSTANCE.getPageDetailArme_PaysOrigine();

		/**
		 * The meta object literal for the '<em><b>Resume</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAGE_DETAIL_ARME__RESUME = eINSTANCE.getPageDetailArme_Resume();

		/**
		 * The meta object literal for the '<em><b>Poids Total Grammes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAGE_DETAIL_ARME__POIDS_TOTAL_GRAMMES = eINSTANCE.getPageDetailArme_PoidsTotalGrammes();

		/**
		 * The meta object literal for the '<em><b>Nb Composants</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAGE_DETAIL_ARME__NB_COMPOSANTS = eINSTANCE.getPageDetailArme_NbComposants();

		/**
		 * The meta object literal for the '<em><b>Scene3 D</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PAGE_DETAIL_ARME__SCENE3_D = eINSTANCE.getPageDetailArme_Scene3D();

		/**
		 * The meta object literal for the '<em><b>Fiches Composants</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PAGE_DETAIL_ARME__FICHES_COMPOSANTS = eINSTANCE.getPageDetailArme_FichesComposants();

		/**
		 * The meta object literal for the '{@link armurerieweb.impl.SceneWebGLImpl <em>Scene Web GL</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerieweb.impl.SceneWebGLImpl
		 * @see armurerieweb.impl.ArmureriewebPackageImpl#getSceneWebGL()
		 * @generated
		 */
		EClass SCENE_WEB_GL = eINSTANCE.getSceneWebGL();

		/**
		 * The meta object literal for the '<em><b>Url Modele</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCENE_WEB_GL__URL_MODELE = eINSTANCE.getSceneWebGL_UrlModele();

		/**
		 * The meta object literal for the '<em><b>Format Web</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCENE_WEB_GL__FORMAT_WEB = eINSTANCE.getSceneWebGL_FormatWeb();

		/**
		 * The meta object literal for the '<em><b>Echelle</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCENE_WEB_GL__ECHELLE = eINSTANCE.getSceneWebGL_Echelle();

		/**
		 * The meta object literal for the '<em><b>Pos X</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCENE_WEB_GL__POS_X = eINSTANCE.getSceneWebGL_PosX();

		/**
		 * The meta object literal for the '<em><b>Pos Y</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCENE_WEB_GL__POS_Y = eINSTANCE.getSceneWebGL_PosY();

		/**
		 * The meta object literal for the '<em><b>Pos Z</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCENE_WEB_GL__POS_Z = eINSTANCE.getSceneWebGL_PosZ();

		/**
		 * The meta object literal for the '{@link armurerieweb.impl.ComposantVueImpl <em>Composant Vue</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerieweb.impl.ComposantVueImpl
		 * @see armurerieweb.impl.ArmureriewebPackageImpl#getComposantVue()
		 * @generated
		 */
		EClass COMPOSANT_VUE = eINSTANCE.getComposantVue();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT_VUE__NOM = eINSTANCE.getComposantVue_Nom();

		/**
		 * The meta object literal for the '<em><b>Materiau</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT_VUE__MATERIAU = eINSTANCE.getComposantVue_Materiau();

		/**
		 * The meta object literal for the '<em><b>Poids Grammes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT_VUE__POIDS_GRAMMES = eINSTANCE.getComposantVue_PoidsGrammes();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT_VUE__DESCRIPTION = eINSTANCE.getComposantVue_Description();

		/**
		 * The meta object literal for the '<em><b>Niveau Profondeur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT_VUE__NIVEAU_PROFONDEUR = eINSTANCE.getComposantVue_NiveauProfondeur();

		/**
		 * The meta object literal for the '<em><b>ASous Composants</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT_VUE__ASOUS_COMPOSANTS = eINSTANCE.getComposantVue_ASousComposants();

		/**
		 * The meta object literal for the '<em><b>Url Modele Specifique</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT_VUE__URL_MODELE_SPECIFIQUE = eINSTANCE.getComposantVue_UrlModeleSpecifique();

		/**
		 * The meta object literal for the '<em><b>Sous Pieces</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPOSANT_VUE__SOUS_PIECES = eINSTANCE.getComposantVue_SousPieces();

	}

} //ArmureriewebPackage
