package com.sa.mn;

import com.sa.inte.IFaceA;

/**
 * Main class MnClsA demonstrates anonymous class implementations of functional interfaces.
 * This class showcases different ways to implement the IFaceA interface using anonymous
 * classes, providing multiple implementations that can be called at runtime.
 * 
 * <p>Key features:
 * <ul>
 *   <li>Demonstrates anonymous inner class creation</li>
 *   <li>Shows multiple interface implementations</li>
 *   <li>Uses String.repeat() for demonstration purposes</li>
 *   <li>Calls interface methods on anonymous instances</li>
 * </ul>
 * 
 * @author Educational Demo
 * @version 1.0
 * @since Java 17
 */
public class MnClsA {
	
	/**
	 * Main method that demonstrates anonymous implementation of IFaceA interface.
	 * 
	 * <p>This method:
	 * <ol>
	 *   <li>Creates first anonymous implementation assigned to a variable</li>
	 *   <li>Invokes the myMeth() method on first implementation</li>
	 *   <li>Prints a separator line of 50 asterisks</li>
	 *   <li>Creates second anonymous implementation inline</li>
	 *   <li>Directly calls myMeth() on the inline implementation</li>
	 * </ol>
	 * 
	 * <p>Example output:
	 * <pre>
	 * This is anon impl for interface
	 * **************************************************
	 * Another anonymous impl
	 * </pre>
	 * 
	 * @param args command line arguments (not used in this implementation)
	 * 
	 * @see IFaceA
	 * @see String#repeat(int)
	 * @see System#out
	 */
	public static void main(String[] args) {
		// Create first anonymous implementation and store in variable
		IFaceA fa = new IFaceA() {
			/**
			 * First anonymous implementation of myMeth() from IFaceA.
			 * Prints a message indicating this is an anonymous implementation.
			 */
			@Override
			public void myMeth() {
				System.out.println("This is anon impl for interface");
			}
		};
		
		// Call the first implementation
		fa.myMeth();
		
		// Print separator line - 50 asterisks
		System.out.println("*".repeat(50));
		
		// Create second anonymous implementation and call directly (inline)
		new IFaceA() {
			/**
			 * Second anonymous implementation of myMeth() from IFaceA.
			 * Demonstrates creating and using an anonymous class inline.
			 */
			@Override
			public void myMeth() {
				System.out.println("Another anonymous impl");
			}
		}.myMeth();
	}
}
