package com.filehandling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Writer {

	public static void main(String[] args) {
		File file1 = new File("Example.txt");
		
//		//append
//		try {
//			FileWriter writer = new FileWriter("Example.txt");
//			writer.write("Besant ");
//			System.out.println("content is written");
//			writer.append("\ntraining institute");
//			System.out.println("content was updated");
//			writer.close();
//			System.out.println("closed the file");
//			
//		}catch(FileNotFoundException e) {
//			System.out.println(e);
//		}
//		catch(IOException e) {
//			System.out.println(e);
//		}
		
		
		
		//Buffered writer
		try {
			BufferedWriter bfw = new BufferedWriter(new FileWriter("Example.txt"));
			bfw.write("This is file handling class");
			bfw.append(" buffered writer topic");
			System.out.println("file is written using buffered writer");
			bfw.close();
		} catch (IOException e) {
			System.out.println(e);
		}
	

	}

}


