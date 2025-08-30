package com.filehandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class File_Operations {

	public static void main(String[] args) {
		
		//craeting
		 File f = new File("Test.txt");
		 try {
			 if(f.createNewFile()) {
				 System.out.println("file is created successfully");
			 }else {
				 System.out.println("File exists already");
			 }
		 }catch(IOException e) {
			 System.out.println(e);
		 }

		 
		 //write
		 
		 try {
			FileWriter fw = new FileWriter("Test.txt");
			fw.write("HI Everyone");
			System.out.println("The content has been written to the file successfully");
			
			fw.close();
			System.out.println("file is closed");
		} catch (IOException e) {
			System.out.println(e);
		}
		
		
		//Read the file
		
//		try {
//			
//			FileReader reader = new FileReader("Test.txt");
//			Scanner scan = new Scanner(f);
//			
//			while(scan.hasNext()) {
//				String word = scan.nextLine();
//				System.out.println(word);
//			}
//			
//			scan.close();
//			
//		}catch(FileNotFoundException e) {
//			System.out.println("file is not present");
//			System.out.println(e);
//		}	
//		catch(IOException e) {
//			System.out.println(e);
//		}

		//delete
		
		
		if(f.delete()) {
			System.out.println("its deleted " + f.getName());
		}else {
			System.out.println("file not deleted ");
		}
	}

}
