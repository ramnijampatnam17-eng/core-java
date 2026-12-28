package com.javaintroduction;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileReadIo2 {

	public static void main(String[] args) throws IOException {
		File f1=new File("C:\\Users\\saini\\OneDrive\\Desktop\\Pictures\\Screenshots\\hello\\sai5\\hello.txt");
		FileReader fr = new FileReader(f1);
		int i = fr.read();
		while(i !=-1) {
			System.out.print((char)i);
			i = fr.read();
			
		}

	}

}
