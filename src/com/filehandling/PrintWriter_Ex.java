package com.filehandling;

import java.io.IOException;
import java.io.PrintWriter;

public class PrintWriter_Ex {

	public static void main(String[] args) {
	
		try {
			PrintWriter pw = new PrintWriter("Example.txt");
			pw.println("Hello from PrintWriter");
			pw.close();
			System.out.println("closed");
		}catch(IOException e) {
			System.out.println(e);
		}
	}

}
