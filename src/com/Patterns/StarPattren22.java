package com.Patterns;

public class StarPattren22 {

	public static void main(String[] args) {
	int i,j,k,l,star=1,space=4,ash=1;
		
		for(i=1;i<=5;i++) {
			
		for(j=1;j<=space;j++) {
			
				System.out.print(" ");
			}
		for(k=1;k<=star;k++) {
			System.out.print("*");
		}
		for(l=1;l<ash;l++) {
			System.out.print("#");
		}
		star=star+1;
		space=space-1;
		ash=ash+1;
		System.out.println();
	}
	}
}

