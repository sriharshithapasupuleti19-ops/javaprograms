package com.Arrays;
import java.util.Scanner;
public class ScannerArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size for an array");
		int size=sc.nextInt();
		int[] arr = new int[size];
		
		System.out.println("Enter elements based on size:"+size);
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		//for even numbers
		System.out.println("Even numbers:");
		for(int a:arr) {
			if(a%2==0) {
				System.out.println(a + " ");
				
			}
			
		}
		

	}

}
