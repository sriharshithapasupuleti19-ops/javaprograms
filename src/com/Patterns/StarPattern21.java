package com.Patterns;

public class StarPattern21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int i,j,k,star=1,space=3;
		
		for(i=1;i<=7;i++) {
			
		for(j=1;j<=space;j++) {
			
				System.out.print(" ");
			}
		for(k=1;k<=star;k++) {
			System.out.print("*");
		}
		if(i<4) {
			star++;
			space--;
		}
		else {
					
		star--;
		space++;
		}
		System.out.println();
	}
	}

}
