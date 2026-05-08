package com.Threads;

public class EvenOddNumbers implements Runnable {
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			if(i%2==0) {
			System.out.println("Even numbers:"+i);
		}
		}
		for(int j=0;j<=10;j++) {
			if(j%2!=0) {
			System.out.println("Odd numbers:"+j);
		}
		}
		
	}
	
	public static void main(String[] args) {
		 EvenOddNumbers r=new  EvenOddNumbers();
		 Thread t = new Thread(r);
		 t.start();
		
	}

	

}
