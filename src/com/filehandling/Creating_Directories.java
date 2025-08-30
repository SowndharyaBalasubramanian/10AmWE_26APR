package com.filehandling;

import java.io.File;
import java.io.IOException;

public class Creating_Directories {

	public static void main(String[] args) {
		
		//create folder
//		File dir = new File("myfolder");
//		
//		if(dir.mkdir()) {
//			System.out.println("folder is created");
//		}else {
//			System.out.println("folder is not created");
//		}
		
		//create file inside the folder
		
//		File file = new File("myfolder/Example.txt");
//		
//		 try {
//			 if(file.createNewFile()) {
//				 System.out.println("file is created successfully " + file.getName());
//			 }else {
//				 System.out.println("File exists already");
//			 }
//		 }catch(IOException e) {
//			 System.out.println(e);
//		 }
		 
		 //nested folders
		 
		 File dir = new File("parent folder/child folder/folder");
			
			if(dir.mkdirs()) {
				System.out.println("folder is created");
			}else {
				System.out.println("folder is not created");
			}
		

	}

}
