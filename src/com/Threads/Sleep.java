package com.Threads;

public class Sleep implements Runnable {
	@Override
	public void run() {
		for(int i=0;i<=5;i++) {
			System.out.println("Number:"+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	public static void main(String[] args) {
		
		Sleep s= new Sleep();
		Thread t = new Thread(s);
		t.start();
	}

	

}
