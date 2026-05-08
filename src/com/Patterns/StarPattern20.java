package com.Patterns;

public class StarPattern20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int i,j,star=0;
		
		for(i=1;i<=7;i++) {
			
		for(j=1;j<=star;j++) {
			
				System.out.print("*");
			}
		if(i<4) {
			star=star+1;
			
		}
		else {
					
		star=star-1;
		
		}
		System.out.println("*");
	}
	}

}
