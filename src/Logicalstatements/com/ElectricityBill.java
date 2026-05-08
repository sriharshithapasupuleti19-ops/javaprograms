package Logicalstatements.com;
import java.util.Scanner;
public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter units Consumed");
		int units=sc.nextInt();
		
		if(units<=100) {
			System.out.println("Low usage");
		}
		else if(units<=300) {
			System.out.println("medium usage");
		}
		else {
			System.out.println("High usage");
		}
			}

}
