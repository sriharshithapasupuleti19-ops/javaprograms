package Logicalstatement.com;

public class PrefectNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("prefect number from 1 to 100 are:");
		for(int num=1;num<=100;num++) {
			int sum=0;
			
			for(int i=1;i<=num/2;i++) {
				if(num%i==0) {
					sum = sum+i;
				}
			}
			if(sum == num && num !=0) {
				System.out.println(num);
			}
		}

	}

}
