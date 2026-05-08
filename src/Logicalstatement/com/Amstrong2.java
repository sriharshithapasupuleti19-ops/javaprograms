package Logicalstatement.com;
import java.util.Scanner;
public class Amstrong2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();

		        int temp = n;
		        int Count = 0;
		        int sum = 0;

		        // Step 1: Count number of digits
		        int t1 = n;
		        while (t1 != 0) {
		            Count++;
		            t1 = t1 / 10;
		        }

		        // Step 2: Calculate Armstrong sum
		        int t2 = n;
		        while (t2 != 0) {
		            int r = t2 % 10;

		            // calculate r^digitCount manually
		            int product = 1;
		            for (int i = 1; i<=Count; i++) {
		                product = product * r;
		            }

		            sum = sum + product;
		            t2 = t2 / 10;
		        }

		        // Step 3: Check result
		        if (temp == sum) {
		            System.out.println("The given number is a Armstrong number");
		        } else {
		            System.out.println("The given number is not a Armstrong number");
		        }
	      }   
      }
