package Logicalstatement.com;
import java.util.Scanner;
public class Swapp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number");
		int a = sc.nextInt();
		System.out.println("Enter second number");

		int a1 =10;
		int b = 20;
		int jar=0;
		
		jar = a;
		a=b;
		b=jar;
		System.out.println("a is swap:"+a);
		System.out.println("b is swap:"+b);

	}

}
