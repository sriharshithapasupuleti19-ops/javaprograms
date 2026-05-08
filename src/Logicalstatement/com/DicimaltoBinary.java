package Logicalstatement.com;
import java.util.Scanner;
public class DicimaltoBinary {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");	
		int n=sc.nextInt();
		
		int r=0;
		
		String binary="";
		while(n!=0) {
			r=n%2;
			n=n/2;
			binary=r+binary;
		}
		System.out.println("Change to Binary:"+binary);

	}

}
