package com.Arrays;

public class RowColumZero {

	public static void main(String[] args) {
		int [][]arr= {
				{1, 1,0},
				{1,1,1},
				{0,1,1}		
		};
		 int rows = arr.length;
	        int cols = arr[0].length;

	        boolean[] row = new boolean[rows];
	        boolean[] col = new boolean[cols];

	        // Find zero positions
	        for(int i=0;i<rows;i++){
	            for(int j=0;j<cols;j++){
	                if(arr[i][j]==0){
	                    row[i] = true;
	                    col[j] = true;
	                }
	            }
	        }

	        // Make row and column zero
	        for(int i=0;i<rows;i++){
	            for(int j=0;j<cols;j++){
	                if(row[i] || col[j]){
	                    arr[i][j] = 0;
	                }
	            }
	        }

	        // Print result
	        for(int i=0;i<rows;i++){
	            for(int j=0;j<cols;j++){
	                System.out.print(arr[i][j] + " ");
	            }
	            System.out.println();
	        }
		}
	}


