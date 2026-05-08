package Logicalstatement.com;
import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		System.out.println("main method stared");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a represent series");
		
		int n=sc.nextInt();
		int n1=0;
		int n2=1;
		int n3=0;
		System.out.println(n1 + " " + n2);
		for (int i = 0; i < n-2; i++) {
			n3 = n1 + n2;// 2
			System.out.print(" " + n3);
			n1 = n2;// 1
			n2 = n3;// 2

		}

	}

}
