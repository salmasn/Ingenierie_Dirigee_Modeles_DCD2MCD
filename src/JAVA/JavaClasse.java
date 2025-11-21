/**
 */
package JAVA;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Java Classe</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link JAVA.JavaClasse#getName <em>Name</em>}</li>
 *   <li>{@link JAVA.JavaClasse#getFields <em>Fields</em>}</li>
 *   <li>{@link JAVA.JavaClasse#getMethodes <em>Methodes</em>}</li>
 * </ul>
 *
 * @see JAVA.JAVAPackage#getJavaClasse()
 * @model
 * @generated
 */
public interface JavaClasse extends JavaElement {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see JAVA.JAVAPackage#getJavaClasse_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link JAVA.JavaClasse#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Fields</b></em>' containment reference list.
	 * The list contents are of type {@link JAVA.Field}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Fields</em>' containment reference list.
	 * @see JAVA.JAVAPackage#getJavaClasse_Fields()
	 * @model containment="true"
	 * @generated
	 */
	EList<Field> getFields();

	/**
	 * Returns the value of the '<em><b>Methodes</b></em>' containment reference list.
	 * The list contents are of type {@link JAVA.Methode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Methodes</em>' containment reference list.
	 * @see JAVA.JAVAPackage#getJavaClasse_Methodes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Methode> getMethodes();

} // JavaClasse
