package com.Collections;

import java.util.ArrayList;

public class UniqueElements {

	public static void main(String[] args) {
		 ArrayList<Integer> list1 = new ArrayList();
		 
		 list1.add(10);
		 list1.add(20);
		 list1.add(30);
	     list1.add(40);

	     ArrayList<Integer> list2 = new ArrayList<>();
	     list2.add(20);
	     list2.add(30);
	     list2.add(50);
	     list2.add(60);

	     
	     ArrayList<Integer> result = new ArrayList<>(list1);
	     result.removeAll(list2);
	     
	     if(result.isEmpty()) {
	    	 System.out.println("No common element found in three lists:");
	    	   }
	     else {
	    	 System.out.println("common element found in three lists:"+result);
	     }
	     
	     System.out.println(" Original List1:"+list1);
	     System.out.println("Original List2:"+list2);
	}
}
