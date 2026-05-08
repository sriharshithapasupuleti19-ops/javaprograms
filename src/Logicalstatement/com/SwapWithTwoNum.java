package Logicalstatement.com;
import java.util.Scanner;

public class SwapWithTwoNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter frist number");
		int a = sc.nextInt();
		System.out.println("Enter second number");
		int b= sc.nextInt();
		
		int a1 = 10;
		int b1 = 20;
		
		a =a+b;
		b=a-b;
		a=a-b;
		System.out.println("a is swap:"+a);
		System.out.println("b is swap:"+b);

	}

}
