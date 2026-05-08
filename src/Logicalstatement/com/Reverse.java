package Logicalstatement.com;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		System.out.println("main method start");
		Scanner s = new Scanner(System.in);
		System.out.println("please enter s number");
		int n = s.nextInt();
		int r=0;
		int rev=0;
		int tem=n;
		
		while(n != 0) {
			r = n%10;// 135%10=5,13%10=3,1%10=1
			n = n/10;//135/10=13,13/10=1,1/10=0
			rev=rev*10+r;//531
			
		}
		System.out.println("Reverse of a number:"+rev);
		

	}

}
