/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab6;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Decrypt {
    public static void main(String[] args) throws Exception {
        Scanner userScanner=new Scanner(System.in);
        System.out.println("Was the given file  encrypted  to be always printable? " +
                "\nEnter 1, else enter 0.");
        /** See Encrypt.java file for explanation
         */
        if(userScanner.nextInt()==1)
            printableDecript();
        else{
            System.out.println("Enter input file name: ");userScanner.nextLine();
            String inputFileName=userScanner.nextLine().trim();
            System.out.println("Enter output file name: ");
            String outputFileName=userScanner.nextLine().trim();

            try{
                File inputFile=new File(inputFileName);
                FileInputStream inputByteFile=new FileInputStream(inputFile);

                File outputFile=new File(outputFileName);
                FileOutputStream outputByteFile=new FileOutputStream(outputFile);

                int b=inputByteFile.read();
                while (b!=-1){
                    b-=10;
                    if(b<0)//Error management: if file is properly encrypted, b cannot be zero, otherwise there will be an exception in the binary writing
                        System.out.println("Given file was not properly encrypted");
                    outputByteFile.write(b);
                    b=inputByteFile.read();
                }
                System.out.println("Decryption complete.");
            }catch (IOException ex){
                System.out.println("Given files are wrong.");
            }
        }

    }
    public static void printableDecript(){
        Scanner userScanner=new Scanner(System.in);
        System.out.println("Enter input file name: ");
        String inputFileName=userScanner.nextLine().trim();
        System.out.println("Enter output file name: ");
        String outputFileName=userScanner.nextLine().trim();

        try{
            File inputFile=new File(inputFileName);
            FileInputStream inputByteFile=new FileInputStream(inputFile);

            File outputFile=new File(outputFileName);
            FileOutputStream outputByteFile=new FileOutputStream(outputFile);

            int b=inputByteFile.read();
            while (b!=-1){
                b-=10;//The value is now decrypted
                if(b<0)
                    System.out.println("Given file was not properly encrypted");
                if(b<32)
                    b=(b-32)+128;
                outputByteFile.write(b);
                b=inputByteFile.read();
            }
            System.out.println("Decryption complete.");
        }catch (IOException ex){
            System.out.println("Given files are wrong.");
        }
    }
}












