package com.Collections;

import java.util.Arrays;
import java.util.List;

public class ForEachLambadExample {

	public static void main(String[] args) {
		 List<String> names = Arrays.asList("Ram", "Sai", "John", "Ravi");

	        // Using forEach with Lambda
	        names.forEach(name -> System.out.println(name));
	}

}
