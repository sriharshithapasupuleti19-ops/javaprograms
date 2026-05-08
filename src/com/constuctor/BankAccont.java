package com.constuctor;

public class BankAccont {

		int accountno;
		String holdername;
		double balance;
		
		BankAccont(int accountno,String holdername){
			this.accountno=accountno;
			this.holdername=holdername;
		}
		BankAccont(BankAccont b,double balance){
			this.accountno=b.accountno;
			this.holdername=b.holdername;
			this.balance = balance;

		}
		public static void main(String[] args) {
			System.out.println("main method started");
			
			BankAccont b1 = new BankAccont(12345687,"Sri");
			b1.show();
			
			BankAccont b2 = new BankAccont(b1,23456789.00);
			b2.show();
		}
		void show() {
			System.out.println("AccountNo:"+accountno);
			System.out.println("HolderName:"+holdername);
			System.out.println("Balance:"+balance);

		

	}

}
