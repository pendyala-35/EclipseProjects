package com;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ByteStream {
	
	public static void main(String[] args) throws IOException {
		
		File file=new File("D:\\Hello.txt");
		FileInputStream fis = null;
		try {
			fis=new FileInputStream(file);
			int temp;
			while((temp=fis.read()) != -1) {
				System.out.print((char)temp);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
		    fis.close();
		}
		
		}
	}


