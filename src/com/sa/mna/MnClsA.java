package com.sa.mna;

import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import com.sa.inte.MyFrame;
import com.sa.inte.MyThr;
import com.sa.inte.MyThrB;
import com.sa.inte.MyThra;
import com.sa.inte.NoteBooks;

public class MnClsA {
	public static void main(String[] args) {
		MyFrame frame=new MyFrame();
		frame.setDefaultCloseOperation(2);
		frame.setVisible(true);
		frame.setSize(500, 500);
		frame.setLayout(new FlowLayout());
	}

	public static void serSortLst() {
		int[] arr1= {21222,21,3,544,87};
		String[] arr2= {"Long Notebook","Short Notebook","Ruled Notebook","Square ruled notebook","Double Ruled notebook"};
		List<NoteBooks> lb=new ArrayList<NoteBooks>();
		for(int i=0;i<arr1.length;i++) {
			lb.add(new NoteBooks(arr1[i],arr2[i]));
		}
		Comparator<NoteBooks> comp=(NoteBooks a,NoteBooks b)->{
			return a.getId()-b.getId();
		};
		Comparator<NoteBooks> compDesc=(NoteBooks a,NoteBooks b)->{
			return b.getId()-a.getId();
		};
		drawLine();
		lb.sort(comp);
		for(NoteBooks nb:lb) {
			System.out.println(nb);
		}
		drawLine();
		lb.sort(compDesc);
		for(NoteBooks nb:lb) {
			System.out.println(nb);
		}
		drawLine();
		Arrays.sort(arr1);
		System.out.println(Arrays.toString(arr1));
		drawLine();
		System.out.println(Arrays.deepToString(lb.toArray()));
		//dont use deeptoString on primitives should be 
		//only used on object arrays
	}

	public static void thrWithParams() {
		MyThrB b=new MyThrB();
		b.setMyVal(10);
		b.start();
	}

	public static void anonGroup() {
		Runnable r1=()->{
			System.out.println("First thread");
		};
		Runnable r2=()->{
			System.out.println("Second thread");
		};
		Runnable r3=()->{
			System.out.println("Third thread");
		};
		Runnable r4=()->{
			System.out.println("Four thread");
		};
		Runnable r5=()->{
			System.out.println("Fifth thread");
		};
		
		Runnable myThrGroup[]= {r1,r2,r3,r4,r5};
		for(Runnable r:myThrGroup) {
			r.run();
		}
	}

	public static void methAb() {
		Runnable thra=()->{
			for (int i = 1; i <= 1000; i++) {
				System.out.println("floor(" + i + ")=" + Math.floor(i-0.0000001));
			}
		};
		thra.run();
	}

	public static void allMethsPrior() {
		MyThr thra = new MyThr();//1
		thra.start();
		drawLine();
		MyThra thrb=new MyThra();//2
		thrb.run();
		drawLine();
		Thread thrc=new Thread(new Runnable() {//3
			@Override
			public void run() {
				for (int i = 1; i <= 1000; i++) {
					System.out.println("Log1p(" + i + ")=" + Math.log1p(i));
				}
			}
		});
		thrc.start();
		drawLine();
		Runnable thrd=new Runnable() {//4
			@Override
			public void run() {
				for (int i = 1; i <= 1000; i++) {
					System.out.println("Sqrt(" + i + ")=" + Math.sqrt(i));
				}
			}
		};
		thrd.run();
		drawLine();
		new Runnable() {//5
			@Override
			public void run() {
				for (int i = 1; i <= 1000; i++) {
					System.out.println("Pow(" + i + ",2)=" + Math.pow(i,2));
				}
			}
		}.run();
		drawLine();
		new Thread(new Runnable() {//6
			@Override
			public void run() {
				for (int i = 1; i <= 1000; i++) {
					System.out.println("Cube(" + i + ",3)=" + Math.pow(i,3));
				}
				
			}
		}).start();
		drawLine();
	}

	public static void drawLine() {
		System.out.println("*".repeat(50));
	}
}
