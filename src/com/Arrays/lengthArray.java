package com.Arrays;

public class lengthArray {

	public static void main(String[] args) {
		String []names= {"Harshi","Ganesh","SriVarshi","laxmi"};
		String min=names[0];
		String max=names[0];
		int length= names.length;
		for(int i = 0;i<names.length;i++) {
			if(names[i].length()<min.length()){
				min=names[i];	
			}
			else if(names[i].length()>min.length()) {
				max = names[i];
			}
		}
		System.out.println("minimun length:"+min);
		
		System.out.println("maxmun length:"+max);	
	}

}
