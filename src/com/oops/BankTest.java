package com.oops;

class Bank {
	int rate=5;
	int getrate() {
		return rate;
	}	
}
class SBI extends Bank {

    int rate = 6;

    @Override
    int getrate() {
        return rate;
    }
}
class HDFC extends Bank {

    int rate = 7;

    @Override
    int getrate() {
        return rate;
    }
}
class ICICI extends Bank {

    int rate = 8;

    @Override
    int getrate() {
        return rate;
    }
}
public class BankTest {
	public static void main(String[] args) {
		Bank b;
		
		  b = new SBI();
        System.out.println("SBI Interest Rate: " + b.getrate() + "%");
        
        b = new HDFC();
        System.out.println("HDFC Interest Rate: " + b.getrate() + "%");
        
        b = new ICICI();
        System.out.println("ICICI Interest Rate: " + b.getrate() + "%");
	}
	}
	
 

