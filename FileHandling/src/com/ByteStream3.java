package com;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class ByteStream3 {
	 public static void main(String[] args) {
		 ByteStream3 b=new ByteStream3();
		 b.fileInput();
		 b.fileOutput();
		 b.imageOutput();
		
	}
	 public void fileInput() {
		 
		 File file=new File("D:\\Hello.txt");
		 FileInputStream fis = null;
		 try {
			 int temp;
			fis=new FileInputStream(file);
			while((temp=fis.read())!=-1) {
				System.out.print((char)temp);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 catch(Exception e) {
			 System.out.println(e);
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
	 public void fileOutput() {
		 Scanner s=new Scanner(System.in);
		 System.out.println("Please enter the input");
		 String input=s.nextLine();
		 File file=new File("D:\\Hello.txt");
		 File file2=new File("D:\\Output.txt");
		 FileInputStream fis = null;
		 FileOutputStream fos = null;
		 try {
			 fis=new FileInputStream(file);
			 fos=new FileOutputStream(file2);
			 String name="My is name is Mohan";//direct input as string
			 fos.write(name.getBytes());
			 fos.write(input.getBytes());//here getBytes is used to write the data in selected text file
			 int temp;
			 while((temp=fis.read())!=-1) {
				 fos.write(temp);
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
			try {
				fos.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		 s.close();
	 }
	 public void imageOutput() {
//		 Scanner s=new Scanner(System.in);
//		 System.out.println("Please enter the input");
//		 String input=s.nextLine();
		 File file=new File("D:\\Image.jfif");
		 File file2=new File("D:\\Image1.jfif");
		 FileInputStream fis = null;
		 FileOutputStream fos = null;
		 try {
			 fis=new FileInputStream(file);
			 fos=new FileOutputStream(file2);
//			 String name="My is name is Mohan";//direct input as string
//			 fos.write(name.getBytes());
		//	 fos.write(input.getBytes());//here getBytes is used to write the data in selected text file
			 int temp;
			 while((temp=fis.read())!=-1) {
				 fos.write(temp);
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
			try {
				fos.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	 }

}
