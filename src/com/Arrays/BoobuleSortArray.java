package com.Arrays;

public class BoobuleSortArray {

	public static void main(String[] args) {
		int[] arr = {10,20,40,60};
		int temp=0;
		int count=0;
		int count1 =0;
		
		for(int i = 0;i<arr.length-1;i++) {
			boolean flag=false;
			count++;
			
		
		for(int j = 0; j<arr.length-1-i;j++) {
			count1++;
			if(arr[j]> arr[j]) {
				temp=arr[j];
				arr[j]=arr[j+1];
				arr[j]=temp;
				 flag = true;
			}
	}
		if(!flag) {
			break;
		}
	}
		System.out.println("Outer Loop Count: " + count);
        System.out.println("Inner Loop Count: " + count1);

}

}