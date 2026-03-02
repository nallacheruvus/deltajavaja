package com.sa.inte;

public class MyThra implements Runnable {
	@Override
	public void run() {
		for (int i = 1; i <= 1000; i++) {
			System.out.println("Log10(" + i + ")=" + Math.log10(i));
		}
	}
}
