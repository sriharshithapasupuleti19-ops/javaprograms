package com.Arrays;

public class MissingArray {

	public static void main(String[] args) {
		int[] arr = { 1, 3, 4, 5, 7, 9 };
		int n = arr[arr.length - 1];
		int j = 0;

		for (int i = 1; i <= n; i++) {
			if (j < arr.length && arr[j] == i) {
				j++;
			}

			else {
				System.out.println("Missing numbers:" + i);
			}

		}
	}
}
