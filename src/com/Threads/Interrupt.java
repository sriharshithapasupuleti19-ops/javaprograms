package com.Threads;

public class Interrupt extends Thread {
	public void run() {
		for(int i=0;i<=4;i++) {
		
			try {
				System.out.println(i);
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				System.out.println("interrupt");
			}
			}
	}

	public static void main(String[] args)throws InterruptedException {
		
		Interrupt i = new Interrupt();
		i.start();
		try {
			Thread.sleep(1000);
			i.interrupt();
		}catch(InterruptedException e) {
			System.out.println(e);
			
		}
	}

}
