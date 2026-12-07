/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /Armurerie3D/model/Armurerie.ecore
 * using:
 *   /Armurerie3D/model/Armurerie.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package armurerie;

// import armurerie.ArmureriePackage;
// import armurerie.ArmurerieTables;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.DataTypeId;
import org.eclipse.ocl.pivot.ids.EnumerationId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.RootPackageId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumeration;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumerationLiteral;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreLibraryOppositeProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorPropertyWithImplementation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.RealValue;

/**
 * ArmurerieTables provides the dispatch tables for the armurerie for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class ArmurerieTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(ArmureriePackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ RootPackageId PACKid_$metamodel$ = IdManager.getRootPackageId("$metamodel$");
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_fr_univ_armes3d_s_armurerie = IdManager.getNsURIPackageId("http://fr.univ.armes3d/armurerie", null, ArmureriePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Arme = ArmurerieTables.PACKid_http_c_s_s_fr_univ_armes3d_s_armurerie.getClassId("Arme", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Catalogue = ArmurerieTables.PACKid_http_c_s_s_fr_univ_armes3d_s_armurerie.getClassId("Catalogue", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Categorie = ArmurerieTables.PACKid_http_c_s_s_fr_univ_armes3d_s_armurerie.getClassId("Categorie", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Class = ArmurerieTables.PACKid_$metamodel$.getClassId("Class", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Composant = ArmurerieTables.PACKid_http_c_s_s_fr_univ_armes3d_s_armurerie.getClassId("Composant", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Modele3D = ArmurerieTables.PACKid_http_c_s_s_fr_univ_armes3d_s_armurerie.getClassId("Modele3D", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EDouble = ArmurerieTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EDouble", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EInt = ArmurerieTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EInt", 0);
	public static final /*@NonInvalid*/ EnumerationId ENUMid_FormatFichier3D = ArmurerieTables.PACKid_http_c_s_s_fr_univ_armes3d_s_armurerie.getEnumerationId("FormatFichier3D");
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ IntegerValue INT_2 = ValueUtil.integerValueOf("2");
	public static final /*@NonInvalid*/ RealValue REA_0_0 = ValueUtil.realValueOf("0.0");
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Arme = TypeId.ORDERED_SET.getSpecializedId(ArmurerieTables.CLSSid_Arme, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Categorie = TypeId.ORDERED_SET.getSpecializedId(ArmurerieTables.CLSSid_Categorie, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Composant = TypeId.ORDERED_SET.getSpecializedId(ArmurerieTables.CLSSid_Composant, true, ValueUtil.ONE_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Composant_0 = TypeId.ORDERED_SET.getSpecializedId(ArmurerieTables.CLSSid_Composant, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId SET_CLSSid_Arme = TypeId.SET.getSpecializedId(ArmurerieTables.CLSSid_Arme, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			ArmurerieTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ArmurerieTables::TypeParameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The type descriptors for each type.
	 */
	public static class Types {
		static {
			Init.initStart();
			TypeParameters.init();
		}

		public static final EcoreExecutorType _Arme = new EcoreExecutorType(ArmureriePackage.Literals.ARME, PACKAGE, 0);
		public static final EcoreExecutorType _Catalogue = new EcoreExecutorType(ArmureriePackage.Literals.CATALOGUE, PACKAGE, 0);
		public static final EcoreExecutorType _Categorie = new EcoreExecutorType(ArmureriePackage.Literals.CATEGORIE, PACKAGE, 0);
		public static final EcoreExecutorType _Composant = new EcoreExecutorType(ArmureriePackage.Literals.COMPOSANT, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _FormatFichier3D = new EcoreExecutorEnumeration(ArmureriePackage.Literals.FORMAT_FICHIER3_D, PACKAGE, 0);
		public static final EcoreExecutorType _Modele3D = new EcoreExecutorType(ArmureriePackage.Literals.MODELE3_D, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Arme,
			_Catalogue,
			_Categorie,
			_Composant,
			_FormatFichier3D,
			_Modele3D
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ArmurerieTables::Types and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragment descriptors for the local elements of each type and its supertypes.
	 */
	public static class Fragments {
		static {
			Init.initStart();
			Types.init();
		}

		private static final ExecutorFragment _Arme__Arme = new ExecutorFragment(Types._Arme, ArmurerieTables.Types._Arme);
		private static final ExecutorFragment _Arme__OclAny = new ExecutorFragment(Types._Arme, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Arme__OclElement = new ExecutorFragment(Types._Arme, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Catalogue__Catalogue = new ExecutorFragment(Types._Catalogue, ArmurerieTables.Types._Catalogue);
		private static final ExecutorFragment _Catalogue__OclAny = new ExecutorFragment(Types._Catalogue, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Catalogue__OclElement = new ExecutorFragment(Types._Catalogue, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Categorie__Categorie = new ExecutorFragment(Types._Categorie, ArmurerieTables.Types._Categorie);
		private static final ExecutorFragment _Categorie__OclAny = new ExecutorFragment(Types._Categorie, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Categorie__OclElement = new ExecutorFragment(Types._Categorie, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Composant__Composant = new ExecutorFragment(Types._Composant, ArmurerieTables.Types._Composant);
		private static final ExecutorFragment _Composant__OclAny = new ExecutorFragment(Types._Composant, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Composant__OclElement = new ExecutorFragment(Types._Composant, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _FormatFichier3D__FormatFichier3D = new ExecutorFragment(Types._FormatFichier3D, ArmurerieTables.Types._FormatFichier3D);
		private static final ExecutorFragment _FormatFichier3D__OclAny = new ExecutorFragment(Types._FormatFichier3D, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _FormatFichier3D__OclElement = new ExecutorFragment(Types._FormatFichier3D, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _FormatFichier3D__OclEnumeration = new ExecutorFragment(Types._FormatFichier3D, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _FormatFichier3D__OclType = new ExecutorFragment(Types._FormatFichier3D, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _Modele3D__Modele3D = new ExecutorFragment(Types._Modele3D, ArmurerieTables.Types._Modele3D);
		private static final ExecutorFragment _Modele3D__OclAny = new ExecutorFragment(Types._Modele3D, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Modele3D__OclElement = new ExecutorFragment(Types._Modele3D, OCLstdlibTables.Types._OclElement);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ArmurerieTables::Fragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The parameter lists shared by operations.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Parameters {
		static {
			Init.initStart();
			Fragments.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ArmurerieTables::Parameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The operation descriptors for each operation of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Operations {
		static {
			Init.initStart();
			Parameters.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ArmurerieTables::Operations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The property descriptors for each property of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Properties {
		static {
			Init.initStart();
			Operations.init();
		}

		public static final ExecutorProperty _Arme__calibre = new EcoreExecutorProperty(ArmureriePackage.Literals.ARME__CALIBRE, Types._Arme, 0);
		public static final ExecutorProperty _Arme__categorie = new EcoreExecutorProperty(ArmureriePackage.Literals.ARME__CATEGORIE, Types._Arme, 1);
		public static final ExecutorProperty _Arme__composants = new EcoreExecutorProperty(ArmureriePackage.Literals.ARME__COMPOSANTS, Types._Arme, 2);
		public static final ExecutorProperty _Arme__description = new EcoreExecutorProperty(ArmureriePackage.Literals.ARME__DESCRIPTION, Types._Arme, 3);
		public static final ExecutorProperty _Arme__fabricant = new EcoreExecutorProperty(ArmureriePackage.Literals.ARME__FABRICANT, Types._Arme, 4);
		public static final ExecutorProperty _Arme__id = new EcoreExecutorProperty(ArmureriePackage.Literals.ARME__ID, Types._Arme, 5);
		public static final ExecutorProperty _Arme__modele3D = new EcoreExecutorProperty(ArmureriePackage.Literals.ARME__MODELE3_D, Types._Arme, 6);
		public static final ExecutorProperty _Arme__nom = new EcoreExecutorProperty(ArmureriePackage.Literals.ARME__NOM, Types._Arme, 7);
		public static final ExecutorProperty _Arme__paysOrigine = new EcoreExecutorProperty(ArmureriePackage.Literals.ARME__PAYS_ORIGINE, Types._Arme, 8);
		public static final ExecutorProperty _Arme__Catalogue__armes = new ExecutorPropertyWithImplementation("Catalogue", Types._Arme, 9, new EcoreLibraryOppositeProperty(ArmureriePackage.Literals.CATALOGUE__ARMES));

		public static final ExecutorProperty _Catalogue__armes = new EcoreExecutorProperty(ArmureriePackage.Literals.CATALOGUE__ARMES, Types._Catalogue, 0);
		public static final ExecutorProperty _Catalogue__categories = new EcoreExecutorProperty(ArmureriePackage.Literals.CATALOGUE__CATEGORIES, Types._Catalogue, 1);
		public static final ExecutorProperty _Catalogue__nom = new EcoreExecutorProperty(ArmureriePackage.Literals.CATALOGUE__NOM, Types._Catalogue, 2);

		public static final ExecutorProperty _Categorie__armes = new EcoreExecutorProperty(ArmureriePackage.Literals.CATEGORIE__ARMES, Types._Categorie, 0);
		public static final ExecutorProperty _Categorie__description = new EcoreExecutorProperty(ArmureriePackage.Literals.CATEGORIE__DESCRIPTION, Types._Categorie, 1);
		public static final ExecutorProperty _Categorie__nom = new EcoreExecutorProperty(ArmureriePackage.Literals.CATEGORIE__NOM, Types._Categorie, 2);
		public static final ExecutorProperty _Categorie__Catalogue__categories = new ExecutorPropertyWithImplementation("Catalogue", Types._Categorie, 3, new EcoreLibraryOppositeProperty(ArmureriePackage.Literals.CATALOGUE__CATEGORIES));

		public static final ExecutorProperty _Composant__description = new EcoreExecutorProperty(ArmureriePackage.Literals.COMPOSANT__DESCRIPTION, Types._Composant, 0);
		public static final ExecutorProperty _Composant__materiau = new EcoreExecutorProperty(ArmureriePackage.Literals.COMPOSANT__MATERIAU, Types._Composant, 1);
		public static final ExecutorProperty _Composant__modele3D = new EcoreExecutorProperty(ArmureriePackage.Literals.COMPOSANT__MODELE3_D, Types._Composant, 2);
		public static final ExecutorProperty _Composant__nom = new EcoreExecutorProperty(ArmureriePackage.Literals.COMPOSANT__NOM, Types._Composant, 3);
		public static final ExecutorProperty _Composant__poidsGrammes = new EcoreExecutorProperty(ArmureriePackage.Literals.COMPOSANT__POIDS_GRAMMES, Types._Composant, 4);
		public static final ExecutorProperty _Composant__sousComposants = new EcoreExecutorProperty(ArmureriePackage.Literals.COMPOSANT__SOUS_COMPOSANTS, Types._Composant, 5);
		public static final ExecutorProperty _Composant__Arme__composants = new ExecutorPropertyWithImplementation("Arme", Types._Composant, 6, new EcoreLibraryOppositeProperty(ArmureriePackage.Literals.ARME__COMPOSANTS));
		public static final ExecutorProperty _Composant__Composant__sousComposants = new ExecutorPropertyWithImplementation("Composant", Types._Composant, 7, new EcoreLibraryOppositeProperty(ArmureriePackage.Literals.COMPOSANT__SOUS_COMPOSANTS));

		public static final ExecutorProperty _Modele3D__cheminFichier = new EcoreExecutorProperty(ArmureriePackage.Literals.MODELE3_D__CHEMIN_FICHIER, Types._Modele3D, 0);
		public static final ExecutorProperty _Modele3D__echelle = new EcoreExecutorProperty(ArmureriePackage.Literals.MODELE3_D__ECHELLE, Types._Modele3D, 1);
		public static final ExecutorProperty _Modele3D__format = new EcoreExecutorProperty(ArmureriePackage.Literals.MODELE3_D__FORMAT, Types._Modele3D, 2);
		public static final ExecutorProperty _Modele3D__positionX = new EcoreExecutorProperty(ArmureriePackage.Literals.MODELE3_D__POSITION_X, Types._Modele3D, 3);
		public static final ExecutorProperty _Modele3D__positionY = new EcoreExecutorProperty(ArmureriePackage.Literals.MODELE3_D__POSITION_Y, Types._Modele3D, 4);
		public static final ExecutorProperty _Modele3D__positionZ = new EcoreExecutorProperty(ArmureriePackage.Literals.MODELE3_D__POSITION_Z, Types._Modele3D, 5);
		public static final ExecutorProperty _Modele3D__Arme__modele3D = new ExecutorPropertyWithImplementation("Arme", Types._Modele3D, 6, new EcoreLibraryOppositeProperty(ArmureriePackage.Literals.ARME__MODELE3_D));
		public static final ExecutorProperty _Modele3D__Composant__modele3D = new ExecutorPropertyWithImplementation("Composant", Types._Modele3D, 7, new EcoreLibraryOppositeProperty(ArmureriePackage.Literals.COMPOSANT__MODELE3_D));
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ArmurerieTables::Properties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragments for all base types in depth order: OclAny first, OclSelf last.
	 */
	public static class TypeFragments {
		static {
			Init.initStart();
			Properties.init();
		}

		private static final ExecutorFragment /*@NonNull*/ [] _Arme =
			{
				Fragments._Arme__OclAny /* 0 */,
				Fragments._Arme__OclElement /* 1 */,
				Fragments._Arme__Arme /* 2 */
			};
		private static final int /*@NonNull*/ [] __Arme = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Catalogue =
			{
				Fragments._Catalogue__OclAny /* 0 */,
				Fragments._Catalogue__OclElement /* 1 */,
				Fragments._Catalogue__Catalogue /* 2 */
			};
		private static final int /*@NonNull*/ [] __Catalogue = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Categorie =
			{
				Fragments._Categorie__OclAny /* 0 */,
				Fragments._Categorie__OclElement /* 1 */,
				Fragments._Categorie__Categorie /* 2 */
			};
		private static final int /*@NonNull*/ [] __Categorie = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Composant =
			{
				Fragments._Composant__OclAny /* 0 */,
				Fragments._Composant__OclElement /* 1 */,
				Fragments._Composant__Composant /* 2 */
			};
		private static final int /*@NonNull*/ [] __Composant = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _FormatFichier3D =
			{
				Fragments._FormatFichier3D__OclAny /* 0 */,
				Fragments._FormatFichier3D__OclElement /* 1 */,
				Fragments._FormatFichier3D__OclType /* 2 */,
				Fragments._FormatFichier3D__OclEnumeration /* 3 */,
				Fragments._FormatFichier3D__FormatFichier3D /* 4 */
			};
		private static final int /*@NonNull*/ [] __FormatFichier3D = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Modele3D =
			{
				Fragments._Modele3D__OclAny /* 0 */,
				Fragments._Modele3D__OclElement /* 1 */,
				Fragments._Modele3D__Modele3D /* 2 */
			};
		private static final int /*@NonNull*/ [] __Modele3D = { 1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Arme.initFragments(_Arme, __Arme);
			Types._Catalogue.initFragments(_Catalogue, __Catalogue);
			Types._Categorie.initFragments(_Categorie, __Categorie);
			Types._Composant.initFragments(_Composant, __Composant);
			Types._FormatFichier3D.initFragments(_FormatFichier3D, __FormatFichier3D);
			Types._Modele3D.initFragments(_Modele3D, __Modele3D);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ArmurerieTables::TypeFragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local operations or local operation overrides for each fragment of each type.
	 */
	public static class FragmentOperations {
		static {
			Init.initStart();
			TypeFragments.init();
		}

		private static final ExecutorOperation /*@NonNull*/ [] _Arme__Arme = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Arme__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Arme__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Catalogue__Catalogue = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Catalogue__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Catalogue__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Categorie__Categorie = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Categorie__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Categorie__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Composant__Composant = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Composant__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Composant__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _FormatFichier3D__FormatFichier3D = {};
		private static final ExecutorOperation /*@NonNull*/ [] _FormatFichier3D__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _FormatFichier3D__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _FormatFichier3D__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _FormatFichier3D__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Modele3D__Modele3D = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Modele3D__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Modele3D__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Arme__Arme.initOperations(_Arme__Arme);
			Fragments._Arme__OclAny.initOperations(_Arme__OclAny);
			Fragments._Arme__OclElement.initOperations(_Arme__OclElement);

			Fragments._Catalogue__Catalogue.initOperations(_Catalogue__Catalogue);
			Fragments._Catalogue__OclAny.initOperations(_Catalogue__OclAny);
			Fragments._Catalogue__OclElement.initOperations(_Catalogue__OclElement);

			Fragments._Categorie__Categorie.initOperations(_Categorie__Categorie);
			Fragments._Categorie__OclAny.initOperations(_Categorie__OclAny);
			Fragments._Categorie__OclElement.initOperations(_Categorie__OclElement);

			Fragments._Composant__Composant.initOperations(_Composant__Composant);
			Fragments._Composant__OclAny.initOperations(_Composant__OclAny);
			Fragments._Composant__OclElement.initOperations(_Composant__OclElement);

			Fragments._FormatFichier3D__FormatFichier3D.initOperations(_FormatFichier3D__FormatFichier3D);
			Fragments._FormatFichier3D__OclAny.initOperations(_FormatFichier3D__OclAny);
			Fragments._FormatFichier3D__OclElement.initOperations(_FormatFichier3D__OclElement);
			Fragments._FormatFichier3D__OclEnumeration.initOperations(_FormatFichier3D__OclEnumeration);
			Fragments._FormatFichier3D__OclType.initOperations(_FormatFichier3D__OclType);

			Fragments._Modele3D__Modele3D.initOperations(_Modele3D__Modele3D);
			Fragments._Modele3D__OclAny.initOperations(_Modele3D__OclAny);
			Fragments._Modele3D__OclElement.initOperations(_Modele3D__OclElement);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ArmurerieTables::FragmentOperations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local properties for the local fragment of each type.
	 */
	public static class FragmentProperties {
		static {
			Init.initStart();
			FragmentOperations.init();
		}

		private static final ExecutorProperty /*@NonNull*/ [] _Arme = {
			ArmurerieTables.Properties._Arme__calibre,
			ArmurerieTables.Properties._Arme__categorie,
			ArmurerieTables.Properties._Arme__composants,
			ArmurerieTables.Properties._Arme__description,
			ArmurerieTables.Properties._Arme__fabricant,
			ArmurerieTables.Properties._Arme__id,
			ArmurerieTables.Properties._Arme__modele3D,
			ArmurerieTables.Properties._Arme__nom,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ArmurerieTables.Properties._Arme__paysOrigine
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Catalogue = {
			ArmurerieTables.Properties._Catalogue__armes,
			ArmurerieTables.Properties._Catalogue__categories,
			ArmurerieTables.Properties._Catalogue__nom,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Categorie = {
			ArmurerieTables.Properties._Categorie__armes,
			ArmurerieTables.Properties._Categorie__description,
			ArmurerieTables.Properties._Categorie__nom,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Composant = {
			ArmurerieTables.Properties._Composant__description,
			ArmurerieTables.Properties._Composant__materiau,
			ArmurerieTables.Properties._Composant__modele3D,
			ArmurerieTables.Properties._Composant__nom,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ArmurerieTables.Properties._Composant__poidsGrammes,
			ArmurerieTables.Properties._Composant__sousComposants
		};

		private static final ExecutorProperty /*@NonNull*/ [] _FormatFichier3D = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Modele3D = {
			ArmurerieTables.Properties._Modele3D__cheminFichier,
			ArmurerieTables.Properties._Modele3D__echelle,
			ArmurerieTables.Properties._Modele3D__format,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			ArmurerieTables.Properties._Modele3D__positionX,
			ArmurerieTables.Properties._Modele3D__positionY,
			ArmurerieTables.Properties._Modele3D__positionZ
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Arme__Arme.initProperties(_Arme);
			Fragments._Catalogue__Catalogue.initProperties(_Catalogue);
			Fragments._Categorie__Categorie.initProperties(_Categorie);
			Fragments._Composant__Composant.initProperties(_Composant);
			Fragments._FormatFichier3D__FormatFichier3D.initProperties(_FormatFichier3D);
			Fragments._Modele3D__Modele3D.initProperties(_Modele3D);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ArmurerieTables::FragmentProperties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of enumeration literals for each enumeration.
	 */
	public static class EnumerationLiterals {
		static {
			Init.initStart();
			FragmentProperties.init();
		}

		public static final EcoreExecutorEnumerationLiteral _FormatFichier3D__GLTF = new EcoreExecutorEnumerationLiteral(ArmureriePackage.Literals.FORMAT_FICHIER3_D.getEEnumLiteral("GLTF"), Types._FormatFichier3D, 0);
		public static final EcoreExecutorEnumerationLiteral _FormatFichier3D__GLB = new EcoreExecutorEnumerationLiteral(ArmureriePackage.Literals.FORMAT_FICHIER3_D.getEEnumLiteral("GLB"), Types._FormatFichier3D, 1);
		public static final EcoreExecutorEnumerationLiteral _FormatFichier3D__OBJ = new EcoreExecutorEnumerationLiteral(ArmureriePackage.Literals.FORMAT_FICHIER3_D.getEEnumLiteral("OBJ"), Types._FormatFichier3D, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _FormatFichier3D = {
			_FormatFichier3D__GLTF,
			_FormatFichier3D__GLB,
			_FormatFichier3D__OBJ
		};

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {
			Types._FormatFichier3D.initLiterals(_FormatFichier3D);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of ArmurerieTables::EnumerationLiterals and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 * The multiple packages above avoid problems with the Java 65536 byte limit but introduce a difficulty in ensuring that
	 * static construction occurs in the disciplined order of the packages when construction may start in any of the packages.
	 * The problem is resolved by ensuring that the static construction of each package first initializes its immediate predecessor.
	 * On completion of predecessor initialization, the residual packages are initialized by starting an initialization in the last package.
	 * This class maintains a count so that the various predecessors can distinguish whether they are the starting point and so
	 * ensure that residual construction occurs just once after all predecessors.
	 */
	private static class Init {
		/**
		 * Counter of nested static constructions. On return to zero residual construction starts. -ve once residual construction started.
		 */
		private static int initCount = 0;

		/**
		 * Invoked at the start of a static construction to defer residual construction until primary constructions complete.
		 */
		private static void initStart() {
			if (initCount >= 0) {
				initCount++;
			}
		}

		/**
		 * Invoked at the end of a static construction to activate residual construction once primary constructions complete.
		 */
		private static void initEnd() {
			if (initCount > 0) {
				if (--initCount == 0) {
					initCount = -1;
					EnumerationLiterals.init();
				}
			}
		}
	}

	static {
		Init.initEnd();
	}

	/*
	 * Force initialization of outer fields. Inner fields are lazily initialized.
	 */
	public static void init() {
		new ArmurerieTables();
	}

	private ArmurerieTables() {
		super(ArmureriePackage.eNS_URI);
	}

	/*
	 * The EClasses whose instances should be cached to support allInstances().
	 */
	private static final EClass allInstancesEClasses /*@NonNull*/ [] = {
		ArmureriePackage.Literals.ARME
	};

	@Override
	public EClass /*@NonNull*/ [] basicGetAllInstancesClasses() {
		return allInstancesEClasses;
	}
}
