package com.Patterns;

public class ButterflyPattern {

	public static void main(String[] args) {
		
		  for(int i = 1; i <= 5; i++) {

	            // Left Stars
	            for(int j = 1; j <= i; j++) {
	                System.out.print("*");
	            }

	            // Spaces
	            for(int j = 1; j <= 2*(5-i); j++) {
	                System.out.print(" ");
	            }

	            // Right Stars
	            for(int j = 1; j <= i; j++) {
	                System.out.print("*");
	            }

	            System.out.println();
		  }
		//lower half
		  for(int i = 5-1; i >= 1; i--) {

	            // Left Stars
	            for(int j = 1; j <= i; j++) {
	                System.out.print("*");
	            }

	            // Spaces
	            for(int j = 1; j <= 2*(5-i); j++) {
	                System.out.print(" ");
	            }

	            // Right Stars
	            for(int j = 1; j <= i; j++) {
	                System.out.print("*");
	            }

	            System.out.println();
		  }
	}

}
