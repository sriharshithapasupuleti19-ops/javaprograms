package Logicalstatements.com;
import java.util.Scanner;

public class TestDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age");
		int age=sc.nextInt();
		
		System.out.println("Are you indian..?");
		boolean flag = sc.nextBoolean();
		
		if(age > 18 && flag == true) {
			System.out.println("You are eligible for vote in india!!");
			System.out.println("You are eligible for Driving in india!!");

		}else {
			System.out.println("You are not eligible for vote in india!!");
		}

	}

}
