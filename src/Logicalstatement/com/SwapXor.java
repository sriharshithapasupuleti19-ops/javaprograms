package Logicalstatement.com;

public class SwapXor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=7;
		int b=8;
		
		a = a^b;
		b = a^b;
		a = b^a;
		
		System.out.println("a is swap:"+a);
		System.out.println("b is swap:"+b);
	}
}
