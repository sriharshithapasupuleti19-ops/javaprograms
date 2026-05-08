package com.Arrays;

public class TargetArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]num= {122,222,236,112};
		int tar=2;
		int count=0;
		
		for(int i=0;i<num.length;i++) {
		int n = num[i];
		
	
			 while (n > 0) {
	                int digit = n % 10;  // get last digit
	                n = n / 10;          // remove last digit

	                if (digit == tar) {
	                    count++;
	                }
			 }
		}
		 System.out.println("Target " + tar + " occurs " + count + " times");
		}
	}


		
		
