  package Logicalstatement.com;
  import java.util.Scanner;
  public class SumOfNum {
	public static void main(String[] args) {
	System.out.println("main method started !");

	Scanner sc = new Scanner(System.in);
	System.out.println("please enter s number: ");
	int n = sc.nextInt();// 234
	int r = 0;
	int sum=n;
	while(sum>9) {
	  sum =0;
	  
	while (n != 0) {
	
		r = n%10; //234%10=4, 23%10=3,2%10=2
		n = n/10;//234/10= 23,23/10=2,2/10=0    
		sum = sum + r;	
	}
	n=sum;
	}
	System.out.println("sum of all numbers : " + sum);
	
  if(sum==1) {
	  System.out.println("It is a magic number");
  }else {
	  System.out.println("It is not a magic number");
  }

  }
  }
