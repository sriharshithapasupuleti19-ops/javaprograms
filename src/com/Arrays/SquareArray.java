package com.Arrays;

public class SquareArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] num={1,2,3,4,5};
		
		for(int i=0;i<num.length;i++) {
			if(i%2==0) {
				num[i]=num[i]*num[i];
				System.out.println(num[i]);
			}
		}
			for(int i=0;i<num.length;i++) {
				if(i%2!=0) {
					num[i]=num[i]*2;
					System.out.println(num[i]);
				}
		}
		
		}
		}
	
	


