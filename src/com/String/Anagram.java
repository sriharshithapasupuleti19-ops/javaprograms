package com.String;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter frist String");
		String str1 = sc.nextLine();
	
		System.out.println("Enter second String");
		String str2 = sc.nextLine();
		
		
		char[]a = str1.toCharArray();
		char[]b = str2.toCharArray();
		
		Arrays.sort(a);
		Arrays.sort(b);
		
		if(Arrays. equals(a,b)) {
			System.out.println("it is a anagram");
		}
		else {
		System.out.println("it is not anagram");
		}
	}

}
