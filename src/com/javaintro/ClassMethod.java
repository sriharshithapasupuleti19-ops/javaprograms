package com.javaintro;
//import java.util.Scanner;

public class ClassMethod {
	int add(int a,int b) {
		return a+b;
		
	}
	int sub(int a,int b) {
		return a-b;
	}
	int mult(int a, int b) {
		return a*b;
		
	}
	
	public static void main(String[] args) {
		//Scanner sc = new Scanner(System.in);
		
		//System.out.println("Enter frist number:") ;
			//int num1 = sc.nextInt();
		
		//System.out.println("Enter second number:");
			//int num2 = sc.nextInt();
		
		ClassMethod m = new ClassMethod();
		
		int sum = m.add(245678,234567);
		int diff = m.sub(245678,2345678);
		int product = m.mult(2456789,345678);
		
		System.out.println("add=" +sum);
		System.out.println("sub="+diff);
		System.out.println("mul="+product);
			
		
			
		

	}

}


