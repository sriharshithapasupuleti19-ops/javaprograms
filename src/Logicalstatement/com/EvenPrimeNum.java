package Logicalstatement.com;

public class EvenPrimeNum {
	static boolean isprime(int n) {
		boolean status = true;
		if(n==0|| n==1) {
			return true;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				status=false;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=2;i<50;i++) {
			if((i%2==0)&& isprime(i)) {
				System.out.println(i+ " ");
			}
		}	

	}

}
