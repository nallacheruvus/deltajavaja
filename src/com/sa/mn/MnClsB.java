package com.sa.mn;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

import com.sa.inte.IEnNoteBooks;
import com.sa.inte.IFaceA;
import com.sa.inte.IFaceB;
import com.sa.inte.IFaceC;
import com.sa.inte.NoteBooks;

/**
 * Main class MnClsB.
 */
public class MnClsB {
	/**
	 * Main method.
	 * @param args command line arguments
	 */
	public static void main(String[] args) {
		//watson
		List<NoteBooks> ls= lsBooks();
		IEnNoteBooks impla=(List<NoteBooks> lsa)->{
			for(NoteBooks n:lsa) {
				System.out.println(n);
			}
		};
		IEnNoteBooks implb=(List<NoteBooks> lsa)->{
			Iterator<NoteBooks> itra=lsa.iterator();
			while(itra.hasNext()) {
				System.out.println(itra.next());
			}
		};
		IEnNoteBooks implc=(List<NoteBooks> lsa)->{
			ListIterator<NoteBooks> itra=lsa.listIterator();
			while(itra.hasNext()) {
				System.out.println(itra.next());
			}
		};
		impla.lsNoteBook(ls);
		System.out.println("******");
		implb.lsNoteBook(ls);
		System.out.println("&&&&&&&&");
		implc.lsNoteBook(ls);
		
	}

	public static List<NoteBooks> lsBooks() {
		int[] arr1= {21222,21,3,544,87};
		String[] arr2= {"Long Notebook","Short Notebook","Ruled Notebook","Square ruled notebook","Double Ruled notebook"};
		List<NoteBooks> lb=new ArrayList<NoteBooks>();
		for(int i=0;i<arr1.length;i++) {
			lb.add(new NoteBooks(arr1[i],arr2[i]));
		}
		return lb;
	}

	/**
	 * Method methBb.
	 */
	private static void methBb() {
		IFaceC fc=(int a)->Math.sqrt(a);
		fc.retRootTwo();
		System.out.println(fc.retRoot(21));
		IFaceC.retCubeNum(21);
	}

	/**
	 * Method methAa.
	 */
	private static void methAa() {
		IFaceC cc = new IFaceC() {
			@Override
			public double retRoot(int a) {
				return Math.sqrt(a);
			}
		};
		cc.retRootTwo();
		double d = cc.retRoot(21);
		System.out.println(d);
		IFaceC.retCubeNum(21);
	}

	/**
	 * Method fourImpl.
	 */
	private static void fourImpl() {
		IFaceA fab = () -> System.out.println("This is using lambda");
		fab.myMeth();
	}

	/**
	 * Method thrdImpl.
	 */
	private static void thrdImpl() {
		IFaceB fabd = (String a) -> {
			String b = "";
			for (int i = a.length() - 1; i >= 0;) {
				b += a.charAt(i);
				i--;
			}
			return b;
		};
	}

	/**
	 * Method secImpl.
	 */
	private static void secImpl() {
		IFaceB fabca = (String a) -> {
			String b = "";
			StringBuilder buf = new StringBuilder(a);
			b = buf.reverse().toString();
			return b;
		};
	}

	/**
	 * Method firImpl.
	 */
	private static void firImpl() {
		IFaceB fabc = methA();
		String j = fabc.revStr("This is a long string which will be reversed");
		System.out.println(j);
	}

	/**
	 * Method methA.
	 * @return IFaceB implementation
	 */
	private static IFaceB methA() {
		IFaceB fabc = (String a) -> {
			String b = "";
			StringBuffer buf = new StringBuffer(a);
			b = buf.reverse().toString();
			return b;
		};// Speed
		return fabc;
	}
}
