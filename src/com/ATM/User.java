package com.ATM;
public class User {
	


	public User(int accno, String userNme, int pin, double balance) {
		super();
		this.accno = accno;
		this.userNme = userNme;
		this.pin = pin;
		this.balance = balance;
	}


	private int accno;
	private String userNme;
	private int pin ;
	private double balance;
	

	public static void main(String[] args) {
		

	
	}


	public int getAccno() {
		return accno;
	}


	public void setAccno(int accno) {
		this.accno = accno;
	}


	public String getUserNme() {
		return userNme;
	}


	public void setUserNme(String userNme) {
		this.userNme = userNme;
	}


	public int getPin() {
		return pin;
	}


	public void setPin(int pin) {
		this.pin = pin;
	}


	public double getBalance() {
		return balance;
	}


	public void setBalance(double balance) {
		this.balance = balance;
	}

}