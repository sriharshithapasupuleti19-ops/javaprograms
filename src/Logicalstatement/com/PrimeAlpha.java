package Logicalstatement.com;

public class PrimeAlpha {
	static boolean isprime(int n) {
		boolean status = true;
		if(n<=1) {
			return false;
		}
		for (int i=2;i<=n/2;i++) {
			if(n%i==0) {
				status = true;
				break;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		char c='A';
		for(int j = 2;j<=26;j++) {
			c++;
			if(isprime(j)) {
				System.out.println(j + "" + c);
			}
		}
	}

}
