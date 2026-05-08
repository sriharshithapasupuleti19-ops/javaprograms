package com.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
public class TestDemoFile1 {

	public static void main(String[] args) throws IOException {
		
		TestDemoFile1  t1 =new TestDemoFile1 ();
			
		FileWriter fw = new FileWriter("C:\\Users\\hp\\Downloads\\Harshi\\Sri1.txt");
		PrintWriter pw = new PrintWriter (fw);
		
		pw.println(100);
		pw.println("hello");
		pw.println('A');
		pw.println(t1);
		pw.println(false);
		pw.println(100f);
		pw.println(10.5);
		
		pw.close();
		fw.close();
		
	}

}
