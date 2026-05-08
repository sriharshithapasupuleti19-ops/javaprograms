package com.oops;

public class EmployeeTest {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		
		e1.setEname("Harshi");
		e1.setEage(18);
		e1.setEsalary(600000);
		
		System.out.println("ename:"+e1.getEname());
		System.out.println("eage:"+e1.getEage());
		System.out.println("esalary:"+e1.getEsalary());		
	}

}
 