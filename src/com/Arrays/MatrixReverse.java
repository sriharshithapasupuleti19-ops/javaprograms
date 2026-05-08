package com.Arrays;

public class MatrixReverse {

	public static void main(String[] args) {
		int [] []arr= {
				{1,2,3},
				{4,5,6},
				{7,8,9}
		};
		for(int i=0;i<arr.length;i++) {
			
			//odd rows multiply with 2
			if(i%2!=0) {
				for(int j=0;j<arr.length;j++) {
					arr[i][j]=arr[i][j]*2;
				}
			}
			//even rows reverse
			else {
				for(int j=0;j<arr.length/2;j++) {
					int temp=arr[i][j];
					arr[i][j]=arr[i][arr.length-1-j];
					arr[i][arr.length-1-j]=temp;	
					}
				}
			}
			//right diagonal square
			for(int i=0;i<arr.length;i++) {
				for(int j=0;j<arr.length;j++) {
					if(i+j==arr.length-1) { // (i==j for left diagonal)
						arr[i][j]=arr[i][j]*arr[i][j];
				}
			}
		}
			//print matrix
			for(int i=0;i<arr.length;i++) {
				for(int j=0;j<arr.length;j++) {
					System.out.print(arr[i][j]+" ");
				}
				System.out.println();
			}
	}
}
