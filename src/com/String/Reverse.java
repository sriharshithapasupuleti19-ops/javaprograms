package com.String;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String:");
		String str = sc.nextLine();//java
		String rstr="";
		
		for(int i=0;i<str.length();i++) {
		char c= str.charAt(i);//ja
		rstr = c+rstr;//avaj
	}
		if(str.equalsIgnoreCase(rstr)) {
			System.out.println("The Given String is palindrome");
		}
		else {
			System.out.println("The Given Sring is not palindrom");
		}
		System.out.println("The Reverse String of a Given String is:"+rstr);

	}

	public String reverse(String string) {
		return null;
	}

}
