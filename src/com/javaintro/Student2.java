package com.javaintro;

public class Student2 {
	int rollNo;
	String name;
	short marks;
	boolean passed;
	
	void showdetails(){
		System.out.println("RollNo:"+rollNo);
		System.out.println("Name:"+name);
		System.out.println("Marks:"+marks);
		System.out.println("passed:"+ passed);
	}
		void showdetails2() {
			System.out.println("RollNo:"+rollNo);
			System.out.println("Name:"+name);
			System.out.println("Marks:"+marks);
			System.out.println("passed:"+passed);	
	}
	
	public static void main(String[] args) {
		
		Student2 s1 = new Student2();
		
		s1. rollNo = 1;
		s1. name =" Harshi";
		s1. marks = 35;
		s1. passed = true;
		
		s1.	 showdetails();
		
		Student2 s2 = new Student2();
		s2.rollNo = 2;
		s2.name = "Ganesh";
		s2.marks = 40;
		s2.passed = true;
		
		s2.showdetails2();		
	}
}


