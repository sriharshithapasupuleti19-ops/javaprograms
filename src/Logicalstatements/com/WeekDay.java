package Logicalstatements.com;
import java.util.Scanner;
public class WeekDay {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a day");
		int day = sc.nextInt();
		
		switch(day) {
		case 1-> System.out.println("Monday is working day");
		case 2-> System.out.println("Tuesday is routine day");
		case 3-> System.out.println("Wensday is common day");
		case 4-> System.out.println("Thursday is routine day");
		case 5-> System.out.println("Friday is always funday");
		case 6-> System.out.println("Saturday is happy day");
		case 7-> System.out.println("Sunday is holiday");
		}

	}

}
