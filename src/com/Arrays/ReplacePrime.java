package com.Arrays;

public class ReplacePrime {

	public static void main(String[] args) {
		  int n = 3;
	        int arr[][] = new int[n][n];

	        int prime = 2; // first prime number

	        for(int i=0;i<n;i++) {
	            for(int j=0;j<n;j++)  {
	                if(isPrime(i+j))  {
	                    arr[i][j] = prime;
	                    prime = nextPrime(prime);
	                }
	                else {
	                    arr[i][j] = 0;
	                }
	            }
	        }

	        // print matrix
	        for(int i=0;i<n;i++)
	        {
	            for(int j=0;j<n;j++)
	            {
	                System.out.print(arr[i][j]+" ");
	            }
	            System.out.println();
	        }
	    }

	    static boolean isPrime(int n)
	    {
	        if(n<=1) return false;

	        for(int i=2;i<=n/2;i++)
	        {
	            if(n%i==0)
	                return false;
	        }
	        return true;
	    }

	    static int nextPrime(int num)
	    {
	        int n = num+1;

	        while(true)
	        {
	            if(isPrime(n))
	                return n;

	            n++;
	        }
	    }
	}
