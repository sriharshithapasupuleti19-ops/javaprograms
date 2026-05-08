package com.ATM;
import java.util.Scanner;

public class ATMSystem {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		User []a=new User[3];
		
		a[0]=new User(88899,"sri",3456,5600.0);
		a[1]=new User(88898,"venkat",5678,9000.0);
		a[2]=new User(88897,"laxmi",9876,6600.0);
		System.out.println("enter account number");
		int accno=sc.nextInt();
		System.out.println("enter pin number");
		int pin=sc.nextInt();
		boolean status=false;
		User user=null;
		
		for(User u:a) {
			if(u.getAccno()==accno&&u.getPin()==pin) {
				status=true;
				user =u;
				break;
				
			}
		}
		
		if (status) {
			System.out.println(user.getUserNme()+"welcome to SBI services");
			boolean flag=true;
			ATMImplimentation atm=new ATMImplimentation(user);
			while(flag) {
				System.out.println("1.checkBalance\n2.deposit\n3.withdraw\n4.pinChange");
				System.out.println("enter your choice");
				int ch=sc.nextInt();
				switch(ch) {
				case 1:
				atm.checkBalance();
				break;
				
				case 2:
					atm.deposit();
					break;
				case 3:
					atm.withdraw();
					break;
				case 4:
					atm.pinChange();
					break;
				case 5:
	
					flag=false;
					System.out.println("thank you for using SBI services");
					break;
					default:
						System.out.println("invalid information");
						
				}
				
			}
		}

	}

}