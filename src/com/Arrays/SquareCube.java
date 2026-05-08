package com.Arrays;

public class SquareCube {

	public static void main(String[] args) {
		int []arr= {2,4,6,9};
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				arr[i]=arr[i]*arr[i];
			}
			else {
				arr[i]=arr[i]*arr[i]*arr[i];
				
			}
			System.out.print(arr[i]+" ");
		}
	
	}

}
