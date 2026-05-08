package com.oops;
import java.util.Scanner;

public class Loans {

		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.println("===== Loan Types =====");
		        System.out.println("1. Home Loan");
		        System.out.println("2. Car Loan");
		        System.out.println("3. Personal Loan");
		        System.out.print("Enter your choice: ");

		        int choice = sc.nextInt();

		        System.out.print("Enter Loan Amount: ");
		        double amount = sc.nextDouble();

		        System.out.print("Enter Time (in years): ");
		        double time = sc.nextDouble();
		        
		        System.out.println("Enter your age");
		        int age=sc.nextInt();

		        double rate = 0;
		        double interest;

		        switch (choice) {

		            case 1:
		                rate = 8.5;  // Home Loan Interest Rate
		                System.out.println("You selected Home Loan");
		                break;

		            case 2:
		                rate = 9.0;  // Car Loan Interest Rate
		                System.out.println("You selected Car Loan");
		                break;

		            case 3:
		                rate = 12.0; // Personal Loan Interest Rate
		                System.out.println("You selected Personal Loan");
		                break;

		            default:
		                System.out.println("Invalid Choice");
		                return;
		        }

		        // Simple Interest Formula
		        interest = (amount * rate * time) / 100;

		        System.out.println("Interest Rate: " + rate + "%");
		        System.out.println("Total Interest: " + interest);
		        System.out.println("Total Amount to Pay: " + (amount + interest));

		        sc.close();
		    }
		}
