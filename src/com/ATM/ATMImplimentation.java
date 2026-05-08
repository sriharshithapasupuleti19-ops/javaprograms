package com.ATM;

import java.util.Scanner;

import com.ATM.ATMinterface.ATMInterface;
public class ATMImplimentation  implements ATMInterface{
	
		Scanner sc=new Scanner(System.in);
		User user;
		
		ATMImplimentation(User u){
			user=u;
		}
		public void checkBalance() {
			System.out.println(user.getUserNme()+"balance:"+user.getBalance());
			
		}

		public void withdraw() {
			System.out.println("enter withdraw amount");
			double amount =sc.nextDouble();
			if(amount>user.getBalance()) {
				System.out.println("insufficent balance");
				
			}
			else {
				double balance=user.getBalance();
				balance=balance-amount;
				user.setBalance(balance);
				System.out.println("withdraw successful");
				
			}
		}

		public void deposit() {
			System.out.println("enter deposit amount");
			double amount=sc.nextDouble();
			if(amount>0) {
				double balance=user.getBalance();
				balance=balance+amount;
				user.setBalance(balance);
				System.out.println("deposit completede successfully");
			}
			else {
				System.out.println("invalid amount");
			}
		}

		public void pinChange() {
			System.out.println("enter old pin");
			int oldpin=sc.nextInt();
			if(oldpin==user.getPin()) {
			System.out.println("enter a new pin");
			int newpin=sc.nextInt();
			user.setPin(newpin);
			System.out.println("your pin was changed successful");
			
			}
			else {
				System.out.println("invalid pin");
			}
			
		}
}
