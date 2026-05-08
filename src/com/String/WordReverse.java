package com.String;

import java.util.Scanner;

public class WordReverse {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc= new Scanner(System.in);
		String str="I love java";
		String [] words=str.split(" ");
		for(int i=words.length-1;i>=0;i--) {
			System.out.print(words[i]+" ");
		}
	}

}
