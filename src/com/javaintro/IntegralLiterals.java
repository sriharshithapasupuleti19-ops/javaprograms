package com.javaintro;

public class IntegralLiterals {
	public static void main(String[] args) {

		IntegralLiterals t1 = new IntegralLiterals();
		//com.javaintro.IntegralLiterals@27716f4

		System.out.println(t1);// address of the object 
		
		int x = 0x27716f4;
		System.out.println(x);
		System.out.println(t1.hashCode());
		
		
		//integral literals
		//Decimal Literals : Base 10 --> 0to9
		
		int a=10;
		int a1 = 123;
		int a2 = 7801;
		int a3 = 1230;
		
		System.out.println(a);
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		
      // octal Literals : 8 ---> 0 to 7
	 // Any number starts with 0 is called octal
		
		int a4 = 0123;
		// 0+1*8^2+2*8^1+3*8^0
		int a5 =0765;
		//0+7*8^2+6*8^1+5*8^0
		int a6 = 0345;
		System.out.println(a4);
		System.out.println(a5);
		System.out.println(a6);
		
		
		//Hexa Decimal : Base 16 --> 0 to 9 a - f --> a=10 b=11 c=12 d=13 e=14 f=15
		// Any number starts with 0x or 0X
		
		int a7 = 0x123;
		//1*16^2+2*16^1+3*16^0
		int a8 = 0xbee;
		//b*16^2+e*16^1+e*16^0
		int a9 = 0xa1b2;
		//a*16^3+1*16^2+b*16^1+2*16^0
		int a10 = 0xdad;
		// d*16^2+a*16^1+d*16^0
		int a11 = 0x123a;
		// 1*16^3+2*16^2+3*16^1+a*16^0
		
		
		System.out.println(a7);
		System.out.println(a8);
		System.out.println(a9);
		System.out.println(a10);
		System.out.println(a11);
			
		
		//Binary Literals : Base 2 --> 0 to 1
		
		int a12 = 0b1010;
		int a13 = 0b1011;
		
		System.out.println(a12);
		System.out.println(a13);
				
	}

}


