package Logicalstatements.com;

public class TestDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Integer a = 10;
		System.out.println(a instanceof Integer);//true
		System.out.println(a instanceof Number);//true
		System.out.println(a instanceof Object);//true
		
		System.out.println(null instanceof Integer);
		
		String s = "Ganesh";
		System.out.println(s instanceof String);//true
		System.out.println(s instanceof Object);//true
	}

}
