package com.javaintro;
import java.util.Scanner;
public class StudentResults {
	int english;
	int telugu;
	int maths;
	int science;
	int social;
	
	void calculateMarks(int english,int telugu,int maths,int science,int social) {	
	}

	public static void main(String[] args) {
		
		Scanner Sc = new Scanner(System.in);
		
		System.out.println("Enter English Marks:");
		int english = Sc.nextInt();
		
		System.out.println("Enter Telugu Marks:");
		int telugu = Sc.nextInt();
		
		System.out.println("Enter Maths Marks:");
		int maths = Sc.nextInt();
		
		System.out.println("Enter Science Marks:");
		int science = Sc.nextInt();
		
		System.out.println("Enter social Marks:");
		int social = Sc.nextInt();
		
		int marks = english+telugu+science+social;
		System.out.println("totalmarks: "+marks);
		double avg = marks/5;
		System.out.println("avg:"+marks);
	}

}


