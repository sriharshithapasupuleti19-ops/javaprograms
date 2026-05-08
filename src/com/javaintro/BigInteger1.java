package com.javaintro;
import java.math.BigInteger;
import java.math.BigDecimal;

	class dog{
		
	}

public class BigInteger1 {
	String name = "Harshi";
	Integer i1 = 100;
	long l = 9951090994l;
	
	BigInteger bi = new BigInteger ("123456789");
	BigInteger bi1 = new BigInteger("243546576879");
	BigDecimal bd = new BigDecimal("9876.54321");
	BigDecimal bd1 = new BigDecimal("12563478.239955");
	
	
	dog d;
	
	
	public static void main(String[] args) {
		System.out.println("main method start");
		BigInteger1 s1 = new BigInteger1();
		System.out.println("Name:"+s1.name);
		System.out.println("Integer:"+s1.i1);
		System.out.println("Long:"+s1.l);
		System.out.println(s1.bi.add(s1.bi1));
		System.out.println(s1.bi.divide(s1.bi1));
		System.out.println(s1.bi.multiply(s1.bi1));
		System.out.println(s1.bi.subtract(s1.bi1));
		System.out.println(s1.bi.mod(s1.bi1));
		
		System.out.println(s1.bd.add(s1.bd1));
		System.out.println(s1.bd.multiply(s1.bd1));
		System.out.println(s1.bd.subtract(s1.bd1));	

	}

}


