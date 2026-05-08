package com.Interface;

public class SBI implements Bank {
	double balance = 1000;
	
	@Override
	public void deposite(double amount) {
		balance += amount;
		System.out.println("Deposited:"+amount);
	}

	@Override
	public void withdraw(double amount) {
		if(amount <= balance) {
			balance -= amount;
			System.out.println("withdrawn:"+amount);
		}
		else {
			System.out.println("Insufficient Balance!");
		}
	}

	@Override
	public void checkBalance() {
		System.out.println("Current Balance:"+balance);
		
	}

}
