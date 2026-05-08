package com.Arrays;

public class MarksRound {

	public static void main(String[] args) {
		int marks []= {28,35,47,99,81};
		for(int i=0;i<marks.length;i++) {
			int round=((marks[i]+5)/10)*10;
			
		System.out.println("original marks:"+marks[i]+"->Rounded marks:"+round);
	}
	}
}
