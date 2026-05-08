package com.Interface;

public class ICICI implements Bank {
	double balance =3000;
	
	@Override
	public void deposite(double amount) {
		balance += amount;
		System.out.println(" ICICI Deposited:"+amount);
	}

	@Override
	public void withdraw(double amount) {
		if(amount <= balance) {
			balance -= amount;
			System.out.println(" ICICI withdrawn:"+amount);
		}
		else {
			System.out.println(" ICICI Insufficient Balance!");
		}
	}

	@Override
	public void checkBalance() {
		System.out.println(" ICICI Current Balance:"+balance);
		
	}

}

