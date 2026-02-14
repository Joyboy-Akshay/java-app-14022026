package com.codegnan.javaapp14022026.filehandling;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FhUsingBufferChar {
    public void readFile(String fileName) {

        File fileToRead = new File(fileName);

        try {
            FileReader inputReader = new FileReader(fileToRead);
            BufferedReader bufferInputReader = new BufferedReader(inputReader);

            int data = 0;
            long startTime = System.currentTimeMillis();
            System.out.println("machine started");
            do {
                data = bufferInputReader.read();
                if (data != -1) {
                    char ch = (char) data;
                    System.out.print(ch);
                }
            } while (data != -1);
            
            long endTime = System.currentTimeMillis();
            System.out.println("machine started");
            long tottalTimeTaken = endTime-startTime;
            System.out.println("total time taken"+tottalTimeTaken);
            
            bufferInputReader.close();
            inputReader.close();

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
        	FileReader inputReader = new FileReader(fileToRead);
            BufferedReader bufferInputReader = new BufferedReader(inputReader);
            
            FileWriter outputWriter = new FileWriter(fileToWrite);
            BufferedWriter bufferOutputWriter = new BufferedWriter(outputWriter);

            int data = 0;
            
            long startTime = System.currentTimeMillis();
            System.out.println("machine started");
            do {
                data= inputReader.read();
                
            
	            if(data!=-1){
	            	bufferOutputWriter.write(data);
	            }
            }
            while (data != -1);
            
            long endTime = System.currentTimeMillis();
            System.out.println("machine started");
            long tottalTimeTaken = endTime-startTime;
            System.out.println("total time taken"+tottalTimeTaken);
            
           
            
            bufferOutputWriter.close();
            outputWriter.close();
            bufferInputReader.close();
            inputReader.close();
            
            
            

        } catch (FileNotFoundException fnfException) {
            fnfException.printStackTrace();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }
}