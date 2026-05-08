package com.String;

public class Rearrange {

	public static void main(String[] args) {
		
		        String input = "going2 to3 school4 iam1";
		        
		        String[] words = input.split(" ");
		        String[] result = new String[words.length];
		        
		        for (String word : words) {
		            // Extract number (position)
		            int pos = word.charAt(word.length() - 1) - '0';
		            
		            // Extract actual word (without number)
		            String actualWord = word.substring(0, word.length() - 1);
		            
		            // Place word in correct position (pos - 1 because index starts from 0)
		            result[pos - 1] = actualWord;
		        }
		        
		        // Join and print result
		        for (String word : result) {
		            System.out.print(word + " ");
		        }
		    }
		}
