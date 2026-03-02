package com.sa.inte;

/**
 * Functional Interface IFaceC.
 */
@FunctionalInterface
public interface IFaceC {
	/**
	 * Returns the root.
	 * @param a the input number
	 * @return the square root
	 */
	public double retRoot(int a);

	/**
	 * Returns root two.
	 */
	default void retRootTwo() {
		System.out.println(Math.sqrt(2));
	}

	/**
	 * Returns cube of number.
	 * @param a the input number
	 */
	static void retCubeNum(int a) {
		System.out.println(Math.pow(a, 3));
	}
}
