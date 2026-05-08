package com.Patterns;

public class MaxNum {

	public static void main(String[] args) {
		
		int[]arr= {2,3,1,5,6,4,8,7};
		int maxArea=0;
		int element=0;
		for(int i=0;i<arr.length;i++) {
			int count=1;
			int R=i+1;
			int L=i-1;
			
			while(R<arr.length && arr[i]<=arr[R]) {
				count++;
				R++;
			}
			while(L>=0 && arr[i]<=arr[L]) {
				L--;
				count++;
			}
			int value = count*arr[i];
			if(value>maxArea) {
				maxArea=value;
				element=arr[i];
			}
		}
		
		System.out.println("maximum area:"+maxArea);
	}

}
