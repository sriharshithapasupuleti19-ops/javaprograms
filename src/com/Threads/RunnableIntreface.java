package com.Threads;

public class RunnableIntreface implements Runnable {
	@Override
	public void run() {
		for (int i=0;i<=5;i++) {
			System.out.println("Numbers:"+i);
		}
		
	}

	public static void main(String[] args) {
		RunnableIntreface r = new RunnableIntreface ();
		Thread t=new Thread(r);
		t.start();
		

	}

	
}
