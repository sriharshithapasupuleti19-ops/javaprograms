package Logicalstatements.com;
import java.util.Scanner;
public class Bonus {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Salary");
		int Salary=sc.nextInt();
		
		if(Salary>=50000) {
			System.out.println("Bonus 10%");
		}
		else if(Salary>=30000) {
			System.out.println("Bonus 7%");
		}
		else {
			System.out.println("Bonus 5%");
		}

	}

}
