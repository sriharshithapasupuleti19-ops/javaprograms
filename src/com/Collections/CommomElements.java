package com.Collections;
import java.util.ArrayList;
public class CommomElements {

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

     ArrayList<Integer> list3 = new ArrayList<>();
     list3.add(30);
     list3.add(20);
     list3.add(70);
     list3.add(80);
     
     ArrayList<Integer> commonList = new ArrayList<>(list1);
     commonList.retainAll(list2);
     commonList.retainAll(list3);
     
     System.out.println("List1:"+list1);
     System.out.println("List2:"+list2);
     System.out.println("List3:"+list3);
     
     if(commonList.isEmpty()) {
    	 System.out.println("No common element found in three lists:");
    	   }
     else {
    	 System.out.println("common element found in three lists:"+commonList);
     }
}
}