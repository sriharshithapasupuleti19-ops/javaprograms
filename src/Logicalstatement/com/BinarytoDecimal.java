package Logicalstatement.com;
import java.util.Scanner;
public class BinarytoDecimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a binary number");
        int n = sc.nextInt();

        int r = 0;
        int decimal = 0;
        int base = 1;

        while (n != 0) {
            r = n % 10;                 // get last binary digit
            decimal = decimal + r * base;
            base = base * 2;
            n = n / 10;                 // remove last digit
        }

        System.out.println("Change to binary: " + decimal);

		        

	}

}
