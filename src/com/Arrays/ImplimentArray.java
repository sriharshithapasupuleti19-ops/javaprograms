package com.Arrays;

public class ImplimentArray {

	public static void main(String[] args) {
		
		int[]arr= {12,51,1,101,57};
		
		for(int i=0;i<arr.length;i++) {
			int num=arr[i];
			int temp=num;
			int sum=0;
			while(temp>0) {
				sum=sum+(temp%10);
				temp=temp/10;
			}
			String result=num+""+sum;
			System.out.println(result);
			//int result=arr[i]*10+sum;
		//	System.out.println(result+"");
		}
		
	}

}
