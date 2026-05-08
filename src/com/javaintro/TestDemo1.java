package com.javaintro;

public class TestDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method started");
		TestDemo1 t1 = new TestDemo1();

	}
	static {
		System.out.println("static block");
	}
	{
		System.out.println("instance block");
	}
}
