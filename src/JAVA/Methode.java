/**
 */
package JAVA;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Methode</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link JAVA.Methode#getName <em>Name</em>}</li>
 *   <li>{@link JAVA.Methode#getReturn <em>Return</em>}</li>
 *   <li>{@link JAVA.Methode#getVisibility <em>Visibility</em>}</li>
 *   <li>{@link JAVA.Methode#getParameters <em>Parameters</em>}</li>
 * </ul>
 *
 * @see JAVA.JAVAPackage#getMethode()
 * @model
 * @generated
 */
public interface Methode extends JavaElement {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see JAVA.JAVAPackage#getMethode_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link JAVA.Methode#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Return</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Return</em>' attribute.
	 * @see #setReturn(String)
	 * @see JAVA.JAVAPackage#getMethode_Return()
	 * @model
	 * @generated
	 */
	String getReturn();

	/**
	 * Sets the value of the '{@link JAVA.Methode#getReturn <em>Return</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Return</em>' attribute.
	 * @see #getReturn()
	 * @generated
	 */
	void setReturn(String value);

	/**
	 * Returns the value of the '<em><b>Visibility</b></em>' attribute.
	 * The literals are from the enumeration {@link JAVA.Listvisibilite}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Visibility</em>' attribute.
	 * @see JAVA.Listvisibilite
	 * @see #setVisibility(Listvisibilite)
	 * @see JAVA.JAVAPackage#getMethode_Visibility()
	 * @model
	 * @generated
	 */
	Listvisibilite getVisibility();

	/**
	 * Sets the value of the '{@link JAVA.Methode#getVisibility <em>Visibility</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Visibility</em>' attribute.
	 * @see JAVA.Listvisibilite
	 * @see #getVisibility()
	 * @generated
	 */
	void setVisibility(Listvisibilite value);

	/**
	 * Returns the value of the '<em><b>Parameters</b></em>' containment reference list.
	 * The list contents are of type {@link JAVA.Parameter}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Parameters</em>' containment reference list.
	 * @see JAVA.JAVAPackage#getMethode_Parameters()
	 * @model containment="true"
	 * @generated
	 */
	EList<Parameter> getParameters();

} // Methode
