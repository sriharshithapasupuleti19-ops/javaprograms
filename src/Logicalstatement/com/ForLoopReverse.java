package Logicalstatement.com;
import java.util.Scanner;

public class ForLoopReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        System.out.println("main method start");
        Scanner s = new Scanner(System.in);

        System.out.println("please enter a number");
        int n = s.nextInt();

        int r = 0;
        int rev = 0;

        // for loop version
        for (; n != 0; n = n / 10) {
            r = n % 10;      // get last digit
            rev = rev * 10 + r; // build reverse number
        }

        System.out.println("Reverse of a number: " + rev);
    }



	}


