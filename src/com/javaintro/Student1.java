package com.javaintro;

public class Student1 {
	int id;
	String name;
	Long mobileNo;
	
	static void showStudent1() {
		 Student1 s1= new  Student1();
		 s1.id = 22;
		 s1.name = "Harshi";
		 s1.mobileNo= 9951090994l;
		 s1.showsStudent1();		
	}
	void showsStudent1() {
		System.out.println(" Student Id:"+id);
		System.out.println(" Student Name:"+name);
		System.out.println(" Student Mobile:"+mobileNo);		
	}
	public static void main(String[] args) {
		
		showStudent1();
	}

}
