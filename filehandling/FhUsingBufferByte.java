package com.codegnan.javaapp14022026.filehandling;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FhUsingBufferByte {
    public void readFile(String fileName) {

        File fileToRead = new File(fileName);

        try {
            FileInputStream inputStream = new FileInputStream(fileToRead);
            BufferedInputStream bufferInputStream = new BufferedInputStream(inputStream);

            int data = 0;
            long startTime = System.currentTimeMillis();
            System.out.println("machine started");
            do {
                data = bufferInputStream.read();
                if (data != -1) {
                    char ch = (char) data;
                    System.out.print(ch);
                }
            } while (data != -1);
            
            long endTime = System.currentTimeMillis();
            System.out.println("machine started");
            long tottalTimeTaken = endTime-startTime;
            System.out.println("total time taken"+tottalTimeTaken);
            
            bufferInputStream.close();
            inputStream.close();

        } catch (FileNotFoundException fnfException) {
            fnfException.printStackTrace();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }
    
    public void writeFile(String readFileName,String writeFileName) {

        File fileToRead = new File(readFileName);
        File fileToWrite = new File(writeFileName);

        try {
            FileInputStream inputStream = new FileInputStream(fileToRead);
            BufferedInputStream bufferInputStream = new BufferedInputStream(inputStream);
            
            FileOutputStream outputStream = new FileOutputStream(fileToWrite);
            BufferedOutputStream bufferOutputStream = new BufferedOutputStream(outputStream);

            int data = 0;
            
            long startTime = System.currentTimeMillis();
            System.out.println("machine started");
            do {
                data= inputStream.read();
                
            
	            if(data!=-1){
	            	bufferOutputStream.write(data);
	            }
            }
            while (data != -1);
            
            long endTime = System.currentTimeMillis();
            System.out.println("machine started");
            long tottalTimeTaken = endTime-startTime;
            System.out.println("total time taken"+tottalTimeTaken);
            
            bufferOutputStream.close();
            outputStream.close();
            bufferInputStream.close();
            inputStream.close();
            
            
            

        } catch (FileNotFoundException fnfException) {
            fnfException.printStackTrace();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }
}
