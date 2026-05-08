package com.Arrays;

public class MergArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr= {1,2,3};
		int[] arr1= {4,5,6,7};
		
		int size=arr.length;
		int size1=arr1.length;
		int merge[]= new int [size+size1];
		for(int i=0;i<size;i++) {
			merge[i]=arr[i];
			for(int j=0;j<size1;j++) {
				merge[size+j]=arr1[j];
				
			}
		}
		for(int i=0;i<merge.length;i++) {
			System.out.print(merge[i]+ " ");
		}
	}

}
