package com.javaintro;

public class Student {
	public static int objectCount = 0;
	public Student() {
		objectCount++;//1 2
	}
	public static int getCount() {
		return objectCount;
	}

	public static void main(String[] args) {
		// Creating an object of student class
		 Student s1 = new  Student();
		 Student s2 = new  Student();
		 Student s3 = new  Student();
		 
		 System.out.println("object Count:"+ Student.getCount());

	}

}
