package com.String;

public class ExceptionProgram {

	public static void main(String[] args) {
		String str = "programming";
		str=str.toLowerCase();
		int[]count = new int[256];
		for(int i=0;i<str.length();i++) {//count each character
			count[str.charAt(i)]++;
			
		}
		boolean[]visited = new boolean[256];
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(!visited[ch]) {
				System.out.println(ch + "_"+ count[ch] + ",");
				visited[ch]=true;
			}
		}
	}

}
