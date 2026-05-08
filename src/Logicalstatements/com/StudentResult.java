package Logicalstatements.com;
import java.util.Scanner;

public class StudentResult {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter student marks:");
		int marks=sc.nextInt();
		String result = (marks>=40)?"pass":"fail";
		
		String grade = (marks>=90)?"A":
					   (marks>=75)?"B":
						(marks>=90)?"C":  
						(marks>=90)?"D": "F";
		
		String scholarship = (marks>=75)?
				"Eligibile for Scholarship":
				"Not Eligibile for Scholarship";
		
		System.out.println("Marks:"+marks);
		System.out.println("Result:"+result);
		System.out.println("Grade:"+grade);
		System.out.println("Scholarship:"+scholarship);

	}

}
