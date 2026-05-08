package com.javaintro;
import java.math.BigDecimal;

public class EmpSalary {
	EmpSalary (){
		
		String name = "Harshi";
		BigDecimal basciSalary = new BigDecimal("5000");
		BigDecimal DA = new BigDecimal("0.08");
		BigDecimal pf = new BigDecimal("0.03");
		BigDecimal gst = new BigDecimal("0.09");
		
			DA =basciSalary .multiply(new BigDecimal(0.08));
			pf = basciSalary.multiply(new BigDecimal(0.03));
			gst =  basciSalary.multiply(new BigDecimal(0.09));
			
			BigDecimal netMonthlysalary = basciSalary;
			
			BigDecimal netAnnualsalary = netMonthlysalary.multiply(new BigDecimal("12"));
			

			System.out.println("BasicSalary:"+ basciSalary);
			System.out.println("DA:"+ DA.add(basciSalary));
			System.out.println("pf:"+ basciSalary.subtract(pf));
			System.out.println("gst:"+ basciSalary.subtract(gst));
			System.out.println("net Annual salary:"+ netAnnualsalary);
				
		
			}
		

		public static void main(String[] args) {
			
			new EmpSalary ();

		}

}
