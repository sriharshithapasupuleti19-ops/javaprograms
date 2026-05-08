package com.Arrays;

public class SubArray {

	public static void main(String[] args) {
		
		int[]arr= {1,2,3,5,2,3,4,5,7,5,6,7,8,9};
		int maxlength=1;
		int currentlength=1;
		int start=0;
		int maxstart=0;
		for(int i=1;i<arr.length;i++) {
			if(arr[i]==arr[i-1]+1) {
				currentlength++;
			}
			else {
				currentlength = 1;
				start = i;
			}
			if(currentlength>maxlength) {
				maxlength=currentlength;
				maxstart = start;
			}
		}
		System.out.println("length:"+maxlength);
		System.out.println("subarry:");
		for(int i= maxstart;i<maxstart+maxlength;i++) {
			System.out.print(arr[i]+"");
		}
		
	}

}
