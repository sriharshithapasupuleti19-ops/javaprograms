package com.Arrays;
//String
//Float
//char
//boolean
//double
//int
public class ForEachLoop {

	public static void main(String[] args) {
	//String
		String[] name = new String[4];
		
		name[0]="Harshi";
		name[1]= "Ganesh";
		name[2]= "Sai";
		name[3]= "Sri";
		
		for (String n:name) {
			System.out.print(n + " ");
		}
	// float
		float[]marks= new float[4];
		
		marks[0] = 65;
		marks[1] = 68;
		marks[2] = 75;
		marks[3] = 80;
		
		for(float n: marks) {
			System.out.println(n + " ");
		}
	//char
		   char[] grade = new char[5];

	        grade[0] = 'A';
	        grade[1] = 'B';
	        grade[2] = 'A';
	        grade[3] = 'C';
	        grade[4] = 'D';

	        for(char n: grade) {
				System.out.println(n + " ");
			}
	//boolean
	        boolean[] status = new boolean[5];

	        status[0] = true;
	        status[1] = false;
	        status[2] = true;
	        status[3] = true;
	        status[4] = false;
	   
	        for(boolean n: status) {
				System.out.println(n + " ");
	        }
	 //double
	        double[]salary = new double[6];
			
			salary[0] = 25000.50;
			salary[1] = 30000.22;
			salary[2] = 35000.02;
			salary[3] = 40000.32;
			salary[4] = 45000.21;
			salary[5] = 20000.45;
			
			  for(double n: salary) {
					System.out.println(n + " ");
			  }
	//int
				int[] a = new int[5];
				
				a [0] = 10;
				a [1] = 20;
				a [2] = 19;
				a [3] = 40;
				a [4] = 16;
				
				  for(int n:a) {
						System.out.println(n + " ");
				  }
				  }
				}
