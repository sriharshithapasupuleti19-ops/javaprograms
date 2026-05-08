package com.Arrays;
import java.util.Random;
import java.util.Scanner;
public class RandomArray {

	public static void main(String[] args) {
		Random r=new Random();
	    Scanner s = new Scanner(System.in);
	   
	    int n=r.nextInt(7);
	    for(int i = 1; i <= 3; i++) {  
	    System.out.println("Enter a number");
		int a = s.nextInt();
		
		if(n== a) {
			System.out.println("You win the prize");
			break;
		}
		if(i==1) {
			System.out.println("You have 2 chances left");
		}
		else if(i==2) {
			System.out.println("You have 1 chances left");
		}
		
		else {
			System.out.println("Better luck next time");
		}
		}
	    System.out.println("random number is:"+ n);
	}

}
