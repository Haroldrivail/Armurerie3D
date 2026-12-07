/**
 */
package armurerie.util;

import armurerie.*;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see armurerie.ArmureriePackage
 * @generated
 */
public class ArmurerieValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final ArmurerieValidator INSTANCE = new ArmurerieValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "armurerie";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Nom Catalogue Non Vide' of 'Catalogue'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CATALOGUE__NOM_CATALOGUE_NON_VIDE = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Nom Et Calibre Non Vides' of 'Arme'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ARME__NOM_ET_CALIBRE_NON_VIDES = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Identifiant Unique' of 'Arme'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ARME__IDENTIFIANT_UNIQUE = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Au Moins Deux Composants' of 'Arme'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ARME__AU_MOINS_DEUX_COMPOSANTS = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Poids Positif Si Renseigne' of 'Composant'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPOSANT__POIDS_POSITIF_SI_RENSEIGNE = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Pas DAuto Inclusion' of 'Composant'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int COMPOSANT__PAS_DAUTO_INCLUSION = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Chemin Fichier Valide' of 'Modele3 D'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MODELE3_D__CHEMIN_FICHIER_VALIDE = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Echelle Positive' of 'Modele3 D'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MODELE3_D__ECHELLE_POSITIVE = 8;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 8;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ArmurerieValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
	  return ArmureriePackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
		switch (classifierID) {
			case ArmureriePackage.CATALOGUE:
				return validateCatalogue((Catalogue)value, diagnostics, context);
			case ArmureriePackage.CATEGORIE:
				return validateCategorie((Categorie)value, diagnostics, context);
			case ArmureriePackage.ARME:
				return validateArme((Arme)value, diagnostics, context);
			case ArmureriePackage.COMPOSANT:
				return validateComposant((Composant)value, diagnostics, context);
			case ArmureriePackage.MODELE3_D:
				return validateModele3D((Modele3D)value, diagnostics, context);
			case ArmureriePackage.FORMAT_FICHIER3_D:
				return validateFormatFichier3D((FormatFichier3D)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCatalogue(Catalogue catalogue, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(catalogue, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(catalogue, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(catalogue, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(catalogue, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(catalogue, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(catalogue, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(catalogue, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(catalogue, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(catalogue, diagnostics, context);
		if (result || diagnostics != null) result &= validateCatalogue_nomCatalogueNonVide(catalogue, diagnostics, context);
		return result;
	}

	/**
	 * Validates the nomCatalogueNonVide constraint of '<em>Catalogue</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCatalogue_nomCatalogueNonVide(Catalogue catalogue, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return catalogue.nomCatalogueNonVide(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCategorie(Categorie categorie, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(categorie, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateArme(Arme arme, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(arme, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(arme, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(arme, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(arme, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(arme, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(arme, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(arme, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(arme, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(arme, diagnostics, context);
		if (result || diagnostics != null) result &= validateArme_auMoinsDeuxComposants(arme, diagnostics, context);
		if (result || diagnostics != null) result &= validateArme_nomEtCalibreNonVides(arme, diagnostics, context);
		if (result || diagnostics != null) result &= validateArme_identifiantUnique(arme, diagnostics, context);
		return result;
	}

	/**
	 * Validates the auMoinsDeuxComposants constraint of '<em>Arme</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateArme_auMoinsDeuxComposants(Arme arme, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return arme.auMoinsDeuxComposants(diagnostics, context);
	}

	/**
	 * Validates the nomEtCalibreNonVides constraint of '<em>Arme</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateArme_nomEtCalibreNonVides(Arme arme, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return arme.nomEtCalibreNonVides(diagnostics, context);
	}

	/**
	 * Validates the identifiantUnique constraint of '<em>Arme</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateArme_identifiantUnique(Arme arme, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return arme.identifiantUnique(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComposant(Composant composant, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(composant, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(composant, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(composant, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(composant, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(composant, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(composant, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(composant, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(composant, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(composant, diagnostics, context);
		if (result || diagnostics != null) result &= validateComposant_pasDAutoInclusion(composant, diagnostics, context);
		if (result || diagnostics != null) result &= validateComposant_poidsPositifSiRenseigne(composant, diagnostics, context);
		return result;
	}

	/**
	 * Validates the pasDAutoInclusion constraint of '<em>Composant</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComposant_pasDAutoInclusion(Composant composant, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return composant.pasDAutoInclusion(diagnostics, context);
	}

	/**
	 * Validates the poidsPositifSiRenseigne constraint of '<em>Composant</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateComposant_poidsPositifSiRenseigne(Composant composant, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return composant.poidsPositifSiRenseigne(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateModele3D(Modele3D modele3D, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(modele3D, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(modele3D, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(modele3D, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(modele3D, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(modele3D, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(modele3D, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(modele3D, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(modele3D, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(modele3D, diagnostics, context);
		if (result || diagnostics != null) result &= validateModele3D_echellePositive(modele3D, diagnostics, context);
		if (result || diagnostics != null) result &= validateModele3D_cheminFichierValide(modele3D, diagnostics, context);
		return result;
	}

	/**
	 * Validates the echellePositive constraint of '<em>Modele3 D</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateModele3D_echellePositive(Modele3D modele3D, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return modele3D.echellePositive(diagnostics, context);
	}

	/**
	 * Validates the cheminFichierValide constraint of '<em>Modele3 D</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateModele3D_cheminFichierValide(Modele3D modele3D, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return modele3D.cheminFichierValide(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateFormatFichier3D(FormatFichier3D formatFichier3D, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //ArmurerieValidator
