package com.javaintro;

public class StationaryCompany {
	int rm = 18000;
	int lc = 12000;
	int ov = 6000;
	double wasteofmaterial = 0.05;
	double scrapewaste = 0.02;
	int additionalcost = 7000;
	int totalproduction = 2000;
	

	public static void main(String[] args) {
		new StationaryCompany();
		int rm = 18000;
		int lc = 12000;
		int ov = 6000;
		int materal = 540;
		int totalcost = 36540;
		int pens = 2000;
		int sumInt = rm + lc +ov+materal;
		int intdiv = totalcost / pens;
		
		System.out.println(sumInt);
		
		double wa = 18000*0.05;
		double sw = 18000*0.02;
		System.out.println("waste of materiial:"+wa);
		System.out.println("scrapwaste:"+sw);
		
		System.out.println(wa-sw);
		System.out.println("totalcost:"+sumInt);
		System.out.println("cost of each pen:"+intdiv);	

	}
}
