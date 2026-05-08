package Logicalstatements.com;
import java.util.Scanner;
public class StudentMarks {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter marks");
	int marks=sc.nextInt();
	System.out.println("Enter attendence percentage");
	double percentage = sc.nextDouble();
	
	if(marks>50 && marks<100 && percentage>80 && percentage<100) {
		System.out.println("student is elgibile for scholarship 10000");
	}
	else {
		System.out.println("student is not  elgibile for scholarship 10000");

	}
	}

}
