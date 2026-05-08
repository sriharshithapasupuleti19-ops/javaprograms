package com.Threads;

	 class MultipleThreads1 implements Runnable {

			@Override
			public void run() {
				for(int i=0;i<=5;i++) {
					System.out.println("numbers:"+i+Thread.currentThread());
				}
			}
			 
		 }
	 public class MultipleThreads implements Runnable {
	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		
	}

	public static void main(String[] args) {
		MultipleThreads m = new MultipleThreads();
		Thread t = new Thread(m);
		
		MultipleThreads1 m1=new MultipleThreads1();
		Thread t1 = new Thread(m1);
		
		t.start();
		t1.start();
		
		
	}
}
