package Logicalstatements.com;
import java.util.Scanner;
public class TestDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter a value");
		int a = sc.nextInt(); 
		
		System.out.println("Enter b value");
		int b = sc.nextInt();
		
		if(a<b) {
			System.out.println(" a value is smaller than b");
		}else {
			System.out.println(" a value is greater than b or equal");
		}
		System.out.println("main method ended");
	}

}
