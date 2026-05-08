package Logicalstatement.com;
import java.util.Scanner;
// sum of digits = product of numbers
public class SpyNum {
	static int digitSum(int num) {
		int sum = 0;
		while(num>0) {
			sum+=num%10;
			num/=10;
		}
		return sum;
	}
	static int digitProduct(int num) {
		int product = 1;
		while(num>0) {
			product*=num%10;
			num = num/10;
		}
		return product;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc. nextInt();
		
		if(digitSum(n)==digitProduct(n))
			System.out.println(n + " it is a spy number");
		else {
			System.out.println(n + " it is not a spy number");
		}
	}

}
