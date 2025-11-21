/**
 */
package MCD;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>FK</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link MCD.FK#getReference <em>Reference</em>}</li>
 * </ul>
 *
 * @see MCD.MCDPackage#getFK()
 * @model
 * @generated
 */
public interface FK extends Colonne {
	/**
	 * Returns the value of the '<em><b>Reference</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Reference</em>' reference.
	 * @see #setReference(Table)
	 * @see MCD.MCDPackage#getFK_Reference()
	 * @model required="true"
	 * @generated
	 */
	Table getReference();

	/**
	 * Sets the value of the '{@link MCD.FK#getReference <em>Reference</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Reference</em>' reference.
	 * @see #getReference()
	 * @generated
	 */
	void setReference(Table value);

} // FK
