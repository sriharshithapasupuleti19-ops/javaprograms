package com.Arrays;

import java.util.Scanner;

public class PrimeArray {
	static boolean isprime(int n) {
		boolean status = true;
		if(n==0 || n==1) {
			return false;
		}
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				status = false;
				break;
			}
		}

		return status;	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size for an array");
		int size=sc.nextInt();
		int[] arr = new int[size];
		
		System.out.println("Enter elements based on size:"+size);
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		
		for (int a : arr) {
			if (isprime(a)) {
				System.out.print(a + " ");
			}
		}
	}

}
