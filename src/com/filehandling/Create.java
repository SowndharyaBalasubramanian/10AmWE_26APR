package com.filehandling;

import java.io.File;
import java.io.IOException;

public class Create {

	public static void main(String[] args) {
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

	}

}
