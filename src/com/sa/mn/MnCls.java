package com.sa.mn;

/**
 * Main class MnCls.
 */
public class MnCls {
	interface IFaceD{
		void methD(int a,int b);
	}
	
	/**
	 * Main method.
	 * @param args command line arguments
	 */
	public static void main(String[] args) {
		IFaceD facA=(int a,int b)->System.out.println(Math.hypot(a, b));
		IFaceD facB=(int a,int b)->System.out.println(Math.sqrt(Math.pow(a, 2)+Math.pow(b, 2)));
		prnLamb(facA, 1, 2);
		prnLamb(facB, 1, 2);
	}

	private static void methBb() {
		IFaceD facd=(int a,int b)->System.out.println(Math.hypot(a, b));
		facd.methD(1, 2);
		System.out.println(Math.sqrt(5));
	}

	private static void methAa() {
		IFaceAImpl im=new IFaceAImpl();
		im.myMeth();
	}
	
	private static void prnLamb(IFaceD f,int a,int b) {
		f.methD(a, b);
	}
}
