package com;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ByteStream1 {
	
	public static void main(String[] args) {
		File file =new File("D:/Hello.txt");
		FileInputStream fis = null;
		try {
			 fis= new FileInputStream(file);
			 int temp;
			 while((temp=fis.read())!=-1) {
				 System.out.print((char)temp);
			 }
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			try {
				fis.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}

}
