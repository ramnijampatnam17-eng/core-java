package com.javaintroduction;

import java.io.File;
import java.io.IOException;
//import java.io.FileReader;
//import java.io.IOException;

public class FileReadIo {

	public static void main(String[] args) throws IOException{
		File f1=new File("C:\\Users\\saini\\OneDrive\\Desktop\\Pictures\\Screenshots\\hello\\sai5");
		f1.mkdir();
		File f2 = new File(f1, "hello.txt");
		f2.createNewFile();
//		FileReader fr=new FileReader(f1);
//		int i = fr.read();
//		while(i !=-1) {
//			System.out.println(i);
//			i = fr.read();
//			
//		}

	}

}
