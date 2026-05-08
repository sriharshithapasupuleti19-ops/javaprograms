package Logicalstatement.com;

public class PrimeNumbers {
	static boolean isprime(int n) {
		boolean status =true;
		if(n==0 || n==1) {
			return true;
		}
		for (int i=2;i<=n/2;i++) {
			if(n%i==0) {
				status=false;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter prime number between 1 and 50:");
		for(int a = 1;a<=50;a++) {
			if(isprime(a)) {
				System.out.print(a + " ");
			}
		}

	}

}
