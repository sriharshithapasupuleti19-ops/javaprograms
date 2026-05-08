package com.javaintro;

public class LiteralsDouble {
	public static void main(String[] args) {
		double d1 = 10.5;
		double d2 = 1.2e3;
		double d3 = 12D;
		double d4 = 0x12d;
		//double d5 = 0x123.5d;//invaild hex literals number
		double d5 = 0123f;
		double d6 = 1230f;
		
		
		
		System.out.println("d1:"+d1);
		System.out.println("d2:"+d2);
		System.out.println(d3);
		System.out.println(d4);
		System.out.println(d5);
		System.out.println(d6);

	}

}
