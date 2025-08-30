package com.filehandling;

import java.io.File;
import java.io.IOException;

public class OtherMethods {

	public static void main(String[] args) {
	
		File f = new File("new file.txt");
		try {
			if(f.createNewFile()) {
				System.out.println("file created" );
			}else {
				System.out.println("file not created");
			}
		} catch (IOException e) {
			System.out.println(e);
		}
		
		System.out.println("file name : " + f.getName());
		System.out.println("file path : " + f.getPath());
		System.out.println("absolute path : " + f.getAbsolutePath());
		System.out.println("file exists : " + f.exists());
		System.out.println(f.isDirectory());
		

	}

}
