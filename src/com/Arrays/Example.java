package com.Arrays;
import java.util.Scanner;
public class Example {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number");
		int num = sc.nextInt();
		
		int square= num * num;
		int temp=square;
		
		//count digits
		int count = 0;
		int t = temp;
		while(t>0) {
			count++;
			t/=10;
		}
		
		//store digits in array
		int[]digits = new int[count];
		int i=0;
		while(temp>0) {
			digits[i]=temp%10;
			temp/=10;
			i++;
		}
		
		//find sum of digit
		int digitSum = 0;
		for(i =0;i<digits.length;i++) {
			digitSum +=digits[i];
		}
		
		//Reduce to single digit
		while(digitSum>=10) {
			int sum=0;
			while(digitSum>0) {
				sum+=digitSum%10;
				digitSum/=10;
			}
			digitSum = sum;
		}
		System.out.println("Square:"+square);
		System.out.println("Single digit sum:"+ digitSum);
		
		if(digitSum==9) {
			System.out.println("Digit sum is 9");
			
		}
		
		
	}

}
