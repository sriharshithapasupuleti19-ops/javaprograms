package com.Arrays;

public class Stock {

	public static void main(String[] args) {
		
		int[]arr= {10,9,1,2,27,3,7};
	     int buyday=1;
	     int sellday=1;
	     int maxProfit=0;
	     int minPrice=arr[0];
	     
	     for(int i=1;i<arr.length;i++) {
	    	 if(arr[i]<minPrice) {
	    		 minPrice=arr[i];
	    		 buyday=i+1;
	    	 }
	    	 int profit=arr[i]-minPrice;//arr[i]=9and minprice=9
	    	 if(profit>maxProfit) {
	    		 maxProfit=profit;
	    		 sellday=i+1;
	    	 }
	    	 
	     }
	     System.out.println("buy on day:"+ buyday + "at price:"+minPrice);
	     System.out.println("sell on day:"+ sellday + "at price:"+arr[sellday-1]);
	     System.out.println("maximum profit:" + maxProfit);
	}

}
