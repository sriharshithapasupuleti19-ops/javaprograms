package com.Arrays;

public class LeaderArray {
	public static void main(String[] args) {

		int[] arr = { 16, 17, 4, 3, 5, 2 };
		int leader = arr[arr.length - 1];// 2
		System.out.println("Leader Element:" + leader);// 2
		for (int i = arr.length - 2; i >= 0; i--) {// 4>0, 3>0, 2>0, 1>0, 0=0
			if (arr[i] > leader) {// 5>2, 3>5-->f, 4>5-->f, 17>5, 16>17-->f
				System.out.println("Leader Element:" + arr[i]);// 5, 17
				leader = arr[i];// 5 17
			}
		}
	}
}