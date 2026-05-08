package com.Threads;

class Tables1 extends Thread {
	public void run () {
		for(int i=1;i<=10;i++) {
			System.out.println("tables 3:"+i*3);
		}
	}
}
 class Tables2 extends Thread {
	public void run () {
		for(int i=1;i<=10;i++) {
			System.out.println("tables 5 :"+i*5);
		}
	}
 }
public class Tables extends Thread {
	public void run () {
		for(int i=1;i<=10;i++) {
			System.out.println("tables 2:"+i*2);
		}
	}

	public static void main(String[] args) throws InterruptedException {
		Tables t= new Tables();
		t.start();
		t.join();
		Tables1 t1=new Tables1();
		t1.start();
		t1.join();
		Tables2 t2=new Tables2();
		t2.start();
		t2.join();
	}

}
