package com.Interface;

public class BankTest {

	public static void main(String[] args) {
		Bank b;
	
		b= new SBI();
		b.checkBalance();
		b.deposite(500);
		b.withdraw(300);
		b.checkBalance();
		
		 b=  new HDFC();
		b.checkBalance();
		b.deposite(1000);
		b.withdraw(500);
		b.checkBalance();
		
		 b=  new ICICI();
			b.checkBalance();
			b.deposite(200);
			b.withdraw(1000);
			b.checkBalance();
	}

}
