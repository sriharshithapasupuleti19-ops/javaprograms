package com.javaintro;

public class ElectricityBill {
	int units = 120;
	double rateperunit = 6.0;
	static double gstpercentage =5;
	static double gstAmount;
	{
	}
	
		static void calculategst(double basicbill) {
			gstAmount = (basicbill*gstpercentage)/100;
	}
		void generatebill() {
			double basicbill = units * rateperunit;
			 calculategst(basicbill);
			 System.out.println(basicbill);
			 double totalbill = basicbill+gstAmount;
			 System.out.println("basicbill:"+basicbill);
			 System.out.println("gstAmount:"+gstAmount);
			 System.out.println("totalbill:"+totalbill);
			 
		}
	public static void main(String[] args) {
		
		ElectricityBill	 e = new ElectricityBill();
		e.generatebill();
		
	}

}


