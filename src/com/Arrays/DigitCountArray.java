package com.Arrays;

public class DigitCountArray {

	public static void main(String[] args) {
		int [] num = {1,12,133,15};
		
		for(int i=0;i<num.length;i++) {
			
			int arr=num[i];
			int temp=arr;
			int count=0;
			
			while(temp>0) {
				count++;
				temp=temp/10;
			}
			System.out.println(arr +""+count);
		}
	}

}
