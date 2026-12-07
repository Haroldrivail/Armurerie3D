/**
 */
package armurerie;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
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
 * @see armurerie.ArmurerieFactory
 * @model kind="package"
 * @generated
 */
public interface ArmureriePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "armurerie";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://fr.univ.armes3d/armurerie";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "armurerie";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ArmureriePackage eINSTANCE = armurerie.impl.ArmureriePackageImpl.init();

	/**
	 * The meta object id for the '{@link armurerie.impl.CatalogueImpl <em>Catalogue</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerie.impl.CatalogueImpl
	 * @see armurerie.impl.ArmureriePackageImpl#getCatalogue()
	 * @generated
	 */
	int CATALOGUE = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE__NOM = 0;

	/**
	 * The feature id for the '<em><b>Categories</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE__CATEGORIES = 1;

	/**
	 * The feature id for the '<em><b>Armes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE__ARMES = 2;

	/**
	 * The number of structural features of the '<em>Catalogue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Catalogue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATALOGUE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link armurerie.impl.CategorieImpl <em>Categorie</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerie.impl.CategorieImpl
	 * @see armurerie.impl.ArmureriePackageImpl#getCategorie()
	 * @generated
	 */
	int CATEGORIE = 1;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATEGORIE__NOM = 0;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATEGORIE__DESCRIPTION = 1;

	/**
	 * The feature id for the '<em><b>Armes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATEGORIE__ARMES = 2;

	/**
	 * The number of structural features of the '<em>Categorie</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATEGORIE_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Categorie</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CATEGORIE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link armurerie.impl.ArmeImpl <em>Arme</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerie.impl.ArmeImpl
	 * @see armurerie.impl.ArmureriePackageImpl#getArme()
	 * @generated
	 */
	int ARME = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME__ID = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME__NOM = 1;

	/**
	 * The feature id for the '<em><b>Calibre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME__CALIBRE = 2;

	/**
	 * The feature id for the '<em><b>Fabricant</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME__FABRICANT = 3;

	/**
	 * The feature id for the '<em><b>Pays Origine</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME__PAYS_ORIGINE = 4;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME__DESCRIPTION = 5;

	/**
	 * The feature id for the '<em><b>Categorie</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME__CATEGORIE = 6;

	/**
	 * The feature id for the '<em><b>Composants</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME__COMPOSANTS = 7;

	/**
	 * The feature id for the '<em><b>Modele3 D</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME__MODELE3_D = 8;

	/**
	 * The number of structural features of the '<em>Arme</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME_FEATURE_COUNT = 9;

	/**
	 * The number of operations of the '<em>Arme</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARME_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link armurerie.impl.ComposantImpl <em>Composant</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerie.impl.ComposantImpl
	 * @see armurerie.impl.ArmureriePackageImpl#getComposant()
	 * @generated
	 */
	int COMPOSANT = 3;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__NOM = 0;

	/**
	 * The feature id for the '<em><b>Materiau</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__MATERIAU = 1;

	/**
	 * The feature id for the '<em><b>Poids Grammes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__POIDS_GRAMMES = 2;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__DESCRIPTION = 3;

	/**
	 * The feature id for the '<em><b>Modele3 D</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__MODELE3_D = 4;

	/**
	 * The feature id for the '<em><b>Sous Composants</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT__SOUS_COMPOSANTS = 5;

	/**
	 * The number of structural features of the '<em>Composant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Composant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSANT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link armurerie.impl.Modele3DImpl <em>Modele3 D</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerie.impl.Modele3DImpl
	 * @see armurerie.impl.ArmureriePackageImpl#getModele3D()
	 * @generated
	 */
	int MODELE3_D = 4;

	/**
	 * The feature id for the '<em><b>Chemin Fichier</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODELE3_D__CHEMIN_FICHIER = 0;

	/**
	 * The feature id for the '<em><b>Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODELE3_D__FORMAT = 1;

	/**
	 * The feature id for the '<em><b>Echelle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODELE3_D__ECHELLE = 2;

	/**
	 * The feature id for the '<em><b>Position X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODELE3_D__POSITION_X = 3;

	/**
	 * The feature id for the '<em><b>Position Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODELE3_D__POSITION_Y = 4;

	/**
	 * The feature id for the '<em><b>Position Z</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODELE3_D__POSITION_Z = 5;

	/**
	 * The number of structural features of the '<em>Modele3 D</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODELE3_D_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Modele3 D</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODELE3_D_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link armurerie.FormatFichier3D <em>Format Fichier3 D</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see armurerie.FormatFichier3D
	 * @see armurerie.impl.ArmureriePackageImpl#getFormatFichier3D()
	 * @generated
	 */
	int FORMAT_FICHIER3_D = 5;


	/**
	 * Returns the meta object for class '{@link armurerie.Catalogue <em>Catalogue</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Catalogue</em>'.
	 * @see armurerie.Catalogue
	 * @generated
	 */
	EClass getCatalogue();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Catalogue#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see armurerie.Catalogue#getNom()
	 * @see #getCatalogue()
	 * @generated
	 */
	EAttribute getCatalogue_Nom();

	/**
	 * Returns the meta object for the containment reference list '{@link armurerie.Catalogue#getCategories <em>Categories</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Categories</em>'.
	 * @see armurerie.Catalogue#getCategories()
	 * @see #getCatalogue()
	 * @generated
	 */
	EReference getCatalogue_Categories();

	/**
	 * Returns the meta object for the containment reference list '{@link armurerie.Catalogue#getArmes <em>Armes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Armes</em>'.
	 * @see armurerie.Catalogue#getArmes()
	 * @see #getCatalogue()
	 * @generated
	 */
	EReference getCatalogue_Armes();

	/**
	 * Returns the meta object for class '{@link armurerie.Categorie <em>Categorie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Categorie</em>'.
	 * @see armurerie.Categorie
	 * @generated
	 */
	EClass getCategorie();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Categorie#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see armurerie.Categorie#getNom()
	 * @see #getCategorie()
	 * @generated
	 */
	EAttribute getCategorie_Nom();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Categorie#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see armurerie.Categorie#getDescription()
	 * @see #getCategorie()
	 * @generated
	 */
	EAttribute getCategorie_Description();

	/**
	 * Returns the meta object for the reference list '{@link armurerie.Categorie#getArmes <em>Armes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Armes</em>'.
	 * @see armurerie.Categorie#getArmes()
	 * @see #getCategorie()
	 * @generated
	 */
	EReference getCategorie_Armes();

	/**
	 * Returns the meta object for class '{@link armurerie.Arme <em>Arme</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Arme</em>'.
	 * @see armurerie.Arme
	 * @generated
	 */
	EClass getArme();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Arme#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see armurerie.Arme#getId()
	 * @see #getArme()
	 * @generated
	 */
	EAttribute getArme_Id();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Arme#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see armurerie.Arme#getNom()
	 * @see #getArme()
	 * @generated
	 */
	EAttribute getArme_Nom();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Arme#getCalibre <em>Calibre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Calibre</em>'.
	 * @see armurerie.Arme#getCalibre()
	 * @see #getArme()
	 * @generated
	 */
	EAttribute getArme_Calibre();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Arme#getFabricant <em>Fabricant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fabricant</em>'.
	 * @see armurerie.Arme#getFabricant()
	 * @see #getArme()
	 * @generated
	 */
	EAttribute getArme_Fabricant();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Arme#getPaysOrigine <em>Pays Origine</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pays Origine</em>'.
	 * @see armurerie.Arme#getPaysOrigine()
	 * @see #getArme()
	 * @generated
	 */
	EAttribute getArme_PaysOrigine();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Arme#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see armurerie.Arme#getDescription()
	 * @see #getArme()
	 * @generated
	 */
	EAttribute getArme_Description();

	/**
	 * Returns the meta object for the reference '{@link armurerie.Arme#getCategorie <em>Categorie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Categorie</em>'.
	 * @see armurerie.Arme#getCategorie()
	 * @see #getArme()
	 * @generated
	 */
	EReference getArme_Categorie();

	/**
	 * Returns the meta object for the containment reference list '{@link armurerie.Arme#getComposants <em>Composants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Composants</em>'.
	 * @see armurerie.Arme#getComposants()
	 * @see #getArme()
	 * @generated
	 */
	EReference getArme_Composants();

	/**
	 * Returns the meta object for the containment reference '{@link armurerie.Arme#getModele3D <em>Modele3 D</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Modele3 D</em>'.
	 * @see armurerie.Arme#getModele3D()
	 * @see #getArme()
	 * @generated
	 */
	EReference getArme_Modele3D();

	/**
	 * Returns the meta object for class '{@link armurerie.Composant <em>Composant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Composant</em>'.
	 * @see armurerie.Composant
	 * @generated
	 */
	EClass getComposant();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Composant#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see armurerie.Composant#getNom()
	 * @see #getComposant()
	 * @generated
	 */
	EAttribute getComposant_Nom();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Composant#getMateriau <em>Materiau</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Materiau</em>'.
	 * @see armurerie.Composant#getMateriau()
	 * @see #getComposant()
	 * @generated
	 */
	EAttribute getComposant_Materiau();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Composant#getPoidsGrammes <em>Poids Grammes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Poids Grammes</em>'.
	 * @see armurerie.Composant#getPoidsGrammes()
	 * @see #getComposant()
	 * @generated
	 */
	EAttribute getComposant_PoidsGrammes();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Composant#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see armurerie.Composant#getDescription()
	 * @see #getComposant()
	 * @generated
	 */
	EAttribute getComposant_Description();

	/**
	 * Returns the meta object for the containment reference '{@link armurerie.Composant#getModele3D <em>Modele3 D</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Modele3 D</em>'.
	 * @see armurerie.Composant#getModele3D()
	 * @see #getComposant()
	 * @generated
	 */
	EReference getComposant_Modele3D();

	/**
	 * Returns the meta object for the containment reference list '{@link armurerie.Composant#getSousComposants <em>Sous Composants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sous Composants</em>'.
	 * @see armurerie.Composant#getSousComposants()
	 * @see #getComposant()
	 * @generated
	 */
	EReference getComposant_SousComposants();

	/**
	 * Returns the meta object for class '{@link armurerie.Modele3D <em>Modele3 D</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Modele3 D</em>'.
	 * @see armurerie.Modele3D
	 * @generated
	 */
	EClass getModele3D();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Modele3D#getCheminFichier <em>Chemin Fichier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Chemin Fichier</em>'.
	 * @see armurerie.Modele3D#getCheminFichier()
	 * @see #getModele3D()
	 * @generated
	 */
	EAttribute getModele3D_CheminFichier();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Modele3D#getFormat <em>Format</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Format</em>'.
	 * @see armurerie.Modele3D#getFormat()
	 * @see #getModele3D()
	 * @generated
	 */
	EAttribute getModele3D_Format();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Modele3D#getEchelle <em>Echelle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Echelle</em>'.
	 * @see armurerie.Modele3D#getEchelle()
	 * @see #getModele3D()
	 * @generated
	 */
	EAttribute getModele3D_Echelle();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Modele3D#getPositionX <em>Position X</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Position X</em>'.
	 * @see armurerie.Modele3D#getPositionX()
	 * @see #getModele3D()
	 * @generated
	 */
	EAttribute getModele3D_PositionX();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Modele3D#getPositionY <em>Position Y</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Position Y</em>'.
	 * @see armurerie.Modele3D#getPositionY()
	 * @see #getModele3D()
	 * @generated
	 */
	EAttribute getModele3D_PositionY();

	/**
	 * Returns the meta object for the attribute '{@link armurerie.Modele3D#getPositionZ <em>Position Z</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Position Z</em>'.
	 * @see armurerie.Modele3D#getPositionZ()
	 * @see #getModele3D()
	 * @generated
	 */
	EAttribute getModele3D_PositionZ();

	/**
	 * Returns the meta object for enum '{@link armurerie.FormatFichier3D <em>Format Fichier3 D</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Format Fichier3 D</em>'.
	 * @see armurerie.FormatFichier3D
	 * @generated
	 */
	EEnum getFormatFichier3D();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ArmurerieFactory getArmurerieFactory();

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
		 * The meta object literal for the '{@link armurerie.impl.CatalogueImpl <em>Catalogue</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerie.impl.CatalogueImpl
		 * @see armurerie.impl.ArmureriePackageImpl#getCatalogue()
		 * @generated
		 */
		EClass CATALOGUE = eINSTANCE.getCatalogue();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CATALOGUE__NOM = eINSTANCE.getCatalogue_Nom();

		/**
		 * The meta object literal for the '<em><b>Categories</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CATALOGUE__CATEGORIES = eINSTANCE.getCatalogue_Categories();

		/**
		 * The meta object literal for the '<em><b>Armes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CATALOGUE__ARMES = eINSTANCE.getCatalogue_Armes();

		/**
		 * The meta object literal for the '{@link armurerie.impl.CategorieImpl <em>Categorie</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerie.impl.CategorieImpl
		 * @see armurerie.impl.ArmureriePackageImpl#getCategorie()
		 * @generated
		 */
		EClass CATEGORIE = eINSTANCE.getCategorie();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CATEGORIE__NOM = eINSTANCE.getCategorie_Nom();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CATEGORIE__DESCRIPTION = eINSTANCE.getCategorie_Description();

		/**
		 * The meta object literal for the '<em><b>Armes</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CATEGORIE__ARMES = eINSTANCE.getCategorie_Armes();

		/**
		 * The meta object literal for the '{@link armurerie.impl.ArmeImpl <em>Arme</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerie.impl.ArmeImpl
		 * @see armurerie.impl.ArmureriePackageImpl#getArme()
		 * @generated
		 */
		EClass ARME = eINSTANCE.getArme();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARME__ID = eINSTANCE.getArme_Id();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARME__NOM = eINSTANCE.getArme_Nom();

		/**
		 * The meta object literal for the '<em><b>Calibre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARME__CALIBRE = eINSTANCE.getArme_Calibre();

		/**
		 * The meta object literal for the '<em><b>Fabricant</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARME__FABRICANT = eINSTANCE.getArme_Fabricant();

		/**
		 * The meta object literal for the '<em><b>Pays Origine</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARME__PAYS_ORIGINE = eINSTANCE.getArme_PaysOrigine();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARME__DESCRIPTION = eINSTANCE.getArme_Description();

		/**
		 * The meta object literal for the '<em><b>Categorie</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ARME__CATEGORIE = eINSTANCE.getArme_Categorie();

		/**
		 * The meta object literal for the '<em><b>Composants</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ARME__COMPOSANTS = eINSTANCE.getArme_Composants();

		/**
		 * The meta object literal for the '<em><b>Modele3 D</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ARME__MODELE3_D = eINSTANCE.getArme_Modele3D();

		/**
		 * The meta object literal for the '{@link armurerie.impl.ComposantImpl <em>Composant</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerie.impl.ComposantImpl
		 * @see armurerie.impl.ArmureriePackageImpl#getComposant()
		 * @generated
		 */
		EClass COMPOSANT = eINSTANCE.getComposant();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT__NOM = eINSTANCE.getComposant_Nom();

		/**
		 * The meta object literal for the '<em><b>Materiau</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT__MATERIAU = eINSTANCE.getComposant_Materiau();

		/**
		 * The meta object literal for the '<em><b>Poids Grammes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT__POIDS_GRAMMES = eINSTANCE.getComposant_PoidsGrammes();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPOSANT__DESCRIPTION = eINSTANCE.getComposant_Description();

		/**
		 * The meta object literal for the '<em><b>Modele3 D</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPOSANT__MODELE3_D = eINSTANCE.getComposant_Modele3D();

		/**
		 * The meta object literal for the '<em><b>Sous Composants</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPOSANT__SOUS_COMPOSANTS = eINSTANCE.getComposant_SousComposants();

		/**
		 * The meta object literal for the '{@link armurerie.impl.Modele3DImpl <em>Modele3 D</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerie.impl.Modele3DImpl
		 * @see armurerie.impl.ArmureriePackageImpl#getModele3D()
		 * @generated
		 */
		EClass MODELE3_D = eINSTANCE.getModele3D();

		/**
		 * The meta object literal for the '<em><b>Chemin Fichier</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODELE3_D__CHEMIN_FICHIER = eINSTANCE.getModele3D_CheminFichier();

		/**
		 * The meta object literal for the '<em><b>Format</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODELE3_D__FORMAT = eINSTANCE.getModele3D_Format();

		/**
		 * The meta object literal for the '<em><b>Echelle</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODELE3_D__ECHELLE = eINSTANCE.getModele3D_Echelle();

		/**
		 * The meta object literal for the '<em><b>Position X</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODELE3_D__POSITION_X = eINSTANCE.getModele3D_PositionX();

		/**
		 * The meta object literal for the '<em><b>Position Y</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODELE3_D__POSITION_Y = eINSTANCE.getModele3D_PositionY();

		/**
		 * The meta object literal for the '<em><b>Position Z</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODELE3_D__POSITION_Z = eINSTANCE.getModele3D_PositionZ();

		/**
		 * The meta object literal for the '{@link armurerie.FormatFichier3D <em>Format Fichier3 D</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see armurerie.FormatFichier3D
		 * @see armurerie.impl.ArmureriePackageImpl#getFormatFichier3D()
		 * @generated
		 */
		EEnum FORMAT_FICHIER3_D = eINSTANCE.getFormatFichier3D();

	}

} //ArmureriePackage
