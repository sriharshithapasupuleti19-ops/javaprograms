package com.Interface;

public class HDFC implements Bank {
	double balance = 2000;

	@Override
	public void deposite(double amount) {
		balance += amount;
		System.out.println(" HDFC Deposited:"+amount);
	}

	@Override
	public void withdraw(double amount) {
		if(amount <= balance) {
			balance -= amount;
			System.out.println(" HDFC withdrawn:"+amount);
		}
		else {
			System.out.println(" HDFC Insufficient Balance!");
		}
	}

	@Override
	public void checkBalance() {
		System.out.println("HDFC Balance:"+balance);
		
	}

}



