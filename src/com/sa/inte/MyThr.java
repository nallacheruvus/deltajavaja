package com.sa.inte;

public class MyThr extends Thread {
	@Override
	public void run() {
		for (int i = 1; i <= 1000; i++) {
			System.out.println("Log(" + i + ")=" + Math.log(i));
		}
	}
}
