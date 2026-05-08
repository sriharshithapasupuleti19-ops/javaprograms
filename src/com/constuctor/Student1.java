package com.constuctor;

public class Student1 {
	int rollno;
	String name;
	String branch;
	
	Student1(int rollno, String name){
		System.out.println("paramarized constructor called");
		this.rollno = rollno;
		this.name = name;
		
	}
	Student1(Student1 s1,String branch){
		this.rollno=s1.rollno;
		this.name = s1.name;
		this.branch=branch;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Student1 s1=new Student1(216,"Harshi");
		s1.show();
		
		Student1 s2=new Student1(s1,"EEE");
		s2.show();

	}
	void show() {
		System.out.println("Rollno:"+rollno);
		System.out.println("Name:"+name);
		System.out.println("branch:"+branch);

	}

}


