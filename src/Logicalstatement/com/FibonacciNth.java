package Logicalstatement.com;

import java.util.Scanner;

public class FibonacciNth {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number");
		int n= s.nextInt();
		int a1=0;
		int b1=1;
		int c1=0;
		
		if(n==1) {
			System.out.println("fibonacci of Nth num:"+a1);
		}
		else if(n==2) {
			System.out.println("fibonacci of Nth number:"+b1);
		}
		else {
			for(int i=3;i<=n;i++) {
				c1=a1+b1;
				a1=b1;
				b1=c1;
			}
			System.out.println("fibonacci of Nth num:"+c1);
		}

	}

}
