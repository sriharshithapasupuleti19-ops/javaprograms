package com.javaintro;

public class PrimitiveData {
	byte b;
	short s;
	int i;
	long l;
	float f;
	double d;
	char c;
	boolean boo;
		
		void showdefault() {
			System.out.println("Default value of byte:"+b);
			System.out.println("Default value of short:"+s);
			System.out.println("Default value of short:"+s);
			System.out.println("Default value of long:"+l);
			System.out.println("Default value of float:"+f);
			System.out.println("Default value of double:"+d);
			System.out.println("Default value of char:"+c);
			System.out.println("Default value of boolean:"+boo);
		}
	
	public static void main(String[] args) {
		PrimitiveData obj = new PrimitiveData();
		
		obj.showdefault();
		
	}

}


