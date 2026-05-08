package com.Arrays;

public class Combination {

	public static void main(String[] args) {
		int [] arr = {1,2,-3,4,-5,-9,7};
		
		int negitiveIndex=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>0) {
				int value = 0;
		for(int j=negitiveIndex;j<arr.length;j++) {
			if(arr[j]<0) {
			value =arr[j];
				negitiveIndex=j+1;
				break;
			}
		}
		System.out.println("["+arr[i]+","+value+"]");
	}

}
	}
}
