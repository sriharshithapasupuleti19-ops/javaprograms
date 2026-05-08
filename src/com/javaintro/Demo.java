package com.javaintro;

public class Demo {
	static {
		int batchNo;
	}
	//instance
	int empId;
	public static void main(String[] args) {
		Demo id = new Demo();
		
		id.empId=216;
		int batchNo = 46;
		
		System.out.println("empId:"+id.empId);
		System.out.println("batchNo:"+batchNo);

	}

}
