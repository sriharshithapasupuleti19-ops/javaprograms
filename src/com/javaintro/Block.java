package com.javaintro;

public class Block {
	
	public static void main(String[]args) {
	System.out.println("main method started");
	Block b1 = new Block();
	

	}
     //static block
	static {
		System.out.println("static block1");
		
	}
	
	static {
		System.out.println("static block2");
	}
}


