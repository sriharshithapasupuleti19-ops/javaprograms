package com.Arrays;

public class SumArray {

    public static void main(String[] args) {

        int[] marks = {35, 65, 43, 55, 71};
        double total = 0;
        double avg;

        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];  
        }

        avg = total / marks.length;     

        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + avg);
    }
}

