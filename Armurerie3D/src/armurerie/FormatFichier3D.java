/**
 */
package armurerie;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Format Fichier3 D</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see armurerie.ArmureriePackage#getFormatFichier3D()
 * @model
 * @generated
 */
public enum FormatFichier3D implements Enumerator {
	/**
	 * The '<em><b>GLTF</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #GLTF_VALUE
	 * @generated
	 * @ordered
	 */
	GLTF(0, "GLTF", "GLTF"),

	/**
	 * The '<em><b>GLB</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #GLB_VALUE
	 * @generated
	 * @ordered
	 */
	GLB(1, "GLB", "GLB"),

	/**
	 * The '<em><b>OBJ</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OBJ_VALUE
	 * @generated
	 * @ordered
	 */
	OBJ(2, "OBJ", "OBJ");

	/**
	 * The '<em><b>GLTF</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #GLTF
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int GLTF_VALUE = 0;

	/**
	 * The '<em><b>GLB</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #GLB
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int GLB_VALUE = 1;

	/**
	 * The '<em><b>OBJ</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OBJ
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int OBJ_VALUE = 2;

	/**
	 * An array of all the '<em><b>Format Fichier3 D</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final FormatFichier3D[] VALUES_ARRAY =
		new FormatFichier3D[] {
			GLTF,
			GLB,
			OBJ,
		};

	/**
	 * A public read-only list of all the '<em><b>Format Fichier3 D</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<FormatFichier3D> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Format Fichier3 D</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static FormatFichier3D get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			FormatFichier3D result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Format Fichier3 D</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static FormatFichier3D getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			FormatFichier3D result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Format Fichier3 D</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static FormatFichier3D get(int value) {
		switch (value) {
			case GLTF_VALUE: return GLTF;
			case GLB_VALUE: return GLB;
			case OBJ_VALUE: return OBJ;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private FormatFichier3D(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
	  return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
	  return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //FormatFichier3D
