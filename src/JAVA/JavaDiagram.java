/**
 */
package JAVA;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Java Diagram</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link JAVA.JavaDiagram#getElements <em>Elements</em>}</li>
 * </ul>
 *
 * @see JAVA.JAVAPackage#getJavaDiagram()
 * @model
 * @generated
 */
public interface JavaDiagram extends EObject {
	/**
	 * Returns the value of the '<em><b>Elements</b></em>' containment reference list.
	 * The list contents are of type {@link JAVA.JavaElement}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Elements</em>' containment reference list.
	 * @see JAVA.JAVAPackage#getJavaDiagram_Elements()
	 * @model containment="true"
	 * @generated
	 */
	EList<JavaElement> getElements();

} // JavaDiagram
