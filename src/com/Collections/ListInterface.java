package com.Collections;
import java.util.ArrayList;
import java.util.List;

public class ListInterface {
	public static void main(String[] args) {
		List<String> l1 = new ArrayList<>();
		l1.add("Python");
		l1.add("C");
		l1.add("C++");
		l1.add("Python");

		System.out.println(l1);

		for (int i = 0; i < l1.size(); i++) {
			if (l1.get(i).equals("Python")) {
				l1.add(i + 1, "Java");
			}
		}
		System.out.println(l1);
		
	}
}
