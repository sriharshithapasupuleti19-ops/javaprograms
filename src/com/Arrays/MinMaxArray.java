package com.Arrays;

public class MinMaxArray {

	public static void main(String[] args) {
		int[]a= {7,8,19,6,22};
		int min=a[0];
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]<min) {
				min=a[i];
			}else if(a[i]>min) {
				max=a[i];
			}
		}
		System.out.println("minimum number:"+min);
		System.out.println("maximum number:"+max);

	}

}
