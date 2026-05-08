package Logicalstatements.com;
import java.util.Scanner;

public class AgeCategory {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter age");
		int age=sc.nextInt();
		
		if(age<13) {
			System.out.println("Child");
		}
		else if(age<20) {
			System.out.println("Teenage");
			
				}
		else if(age<60) {
			System.out.println("Adult");
		}
		else {
			System.out.println("senior Citizen");
		}
	}

}
