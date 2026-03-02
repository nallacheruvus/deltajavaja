package com.sa.inte;

public class MyThrB extends Thread {
	private int myVal;

	public int getMyVal() {
		return myVal;
	}

	public void setMyVal(int myVal) {
		this.myVal = myVal;
	}
	
	@Override
	public void start() {
		for (int i = 1; i <= this.myVal; i++) {
			System.out.println("*******sqrt(" + i + ")=" + Math.sqrt(i));
		}
	}
}
