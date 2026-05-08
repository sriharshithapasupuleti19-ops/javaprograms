package com.Arrays;

public class RepeatArray {
		public static void main(String[] args) {
			int []arr= {1,1,2,1,3,1,9,3,2,1,2,3};
			int maxCount=0;
			int mostRePeated=arr[0];
			
			for(int i=0;i<arr.length;i++) {
				int count=0;
				for(int j=0;j<arr.length;j++) {
					if(arr[i]==arr[j]) {
						count++;
					}
					 
				}
				
			
			if(count>maxCount) {
				maxCount=count;
				mostRePeated=arr[i];
			}
			}
			
			  int max = arr[0];
		        int secondMax = Integer.MIN_VALUE;
		        int min = arr[0];

		        for (int i = 0; i < arr.length; i++) {

			        
			        if (arr[i] > max) {
		                secondMax = max;
		                max = arr[i];
		                
		            } else if (arr[i] > secondMax && arr[i] != max) {
		                secondMax = arr[i];
		            }
			        if (arr[i] < min) {
		                min = arr[i];
		            }

			 }
			System.out.println("mostRepeated Element:"+mostRePeated);
			
			 System.out.println("Maximum Element: " + max  );
		     System.out.println("Second Maximum Element: " + secondMax );
		     System.out.println("Minimum Element: " + min);
	}

}
