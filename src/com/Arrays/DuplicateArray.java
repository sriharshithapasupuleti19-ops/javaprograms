package com.Arrays;

public class DuplicateArray {

	public static void main(String[] args) {
		
		int [] num = {2,3,6,2,3,6,6};
		System.out.println("Duplicate elements are:");
		for (int i=0;i<num.length;i++) {
			int count=0;
			for (int j = i + 1; j < num.length; j++) {
			if(num[i]==num[j]) {
				count=1;
				count++;
			}
			}
			if(count==0)
				System.out.println(num[i]);
				
			}	
			}
		}

	