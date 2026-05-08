package com.Collections;
interface Reverse {
    String reverse(String str);
}
public class ReverseStringLambad {

	public static void main(String[] args) {
		   Reverse rs = (str) -> {
	            String rev = "";

	            for (int i = str.length() - 1; i >= 0; i--) {
	                rev = rev + str.charAt(i);
	            }

	            return rev;
	        };

	        String result = rs.reverse("Java");

	        System.out.println("Reversed String: " + result);
	}

}
