package com.Arrays;

public class SelectionSort {

	public static void main(String[] args) {
		int[]arr= {20,30,5,1,3,4};
		int temp=0;
		for(int i=0;i<arr.length;i++) {
			int MinIndex=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[MinIndex]) {
					MinIndex=j;	
				}
			}
			temp=arr[i];
			arr[i]=arr[MinIndex];
			arr[MinIndex]=temp;
		}
		for(int n:arr) {
			System.out.println(n +" ");
		}
	}

}
