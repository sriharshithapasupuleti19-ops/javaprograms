package Logicalstatement.com;

import java.util.Scanner;
public class StrongNum {
	static int Factorial(int n) {
		int Fact=1;
		for (int i=n;i>=1;i--) {
			Fact = Fact*i;
		}
		return Fact;
	}	
	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter number");
		int n=s.nextInt();
		int r=0;
		int temp=n;
		int sum=0;
		
		while(n!=0) {
			r= n%10;//145%10=5,14%10=4,1%10=1
			n=n/10;//145/10=14,14/10=1,1/10=0
			sum = sum + Factorial(r);
		}
		if(sum==temp) {
			System.out.println("It is a Strong Num");
		}
		else {
			System.out.println("It is not Strong Num");
		}
			

	}

}
