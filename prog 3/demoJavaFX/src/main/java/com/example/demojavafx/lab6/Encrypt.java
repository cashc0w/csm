/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab6;

import java.io.*;
import java.util.Scanner;

public class Encrypt {
    public static void main(String[] args) throws Exception {
        Scanner userScanner=new Scanner(System.in);
        System.out.println("Want to give a printable file and recieve a printable encrypted file? " +
                "\nEnter 1, else enter 0.");
        /** Given a text file, if the file contains characters v, w, x, y, z, {, |, }, ~, 
         *  then the encrypted file will not be printable since the ASCII characters 128 (v +10)
         *  and above are not printable. The file can still be encrypted, but one cannot view its
         *  content. To avoid this, the user may Enter 1. In this case, v+10 goes to
         *  ASCII character 32 (' ') instead of the problematic ASCII character 128, and so on.
         */
        if(userScanner.nextInt()==1)
            printableEncript();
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
                    b+=10;
                    outputByteFile.write(b);
                    b=inputByteFile.read();
                }
                System.out.println("Encryption complete.");
            }catch (IOException ex){
                System.out.println("Given files are wrong.");
            }
        }

    }
    public static void printableEncript(){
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
                b+=10;//The value is now encrypted
                if(b>127)
                    b=(b-127)+31;
                outputByteFile.write(b);
                b=inputByteFile.read();
            }
            System.out.println("Encryption complete.");
        }catch (IOException ex){
            System.out.println("Given files are wrong.");
        }
    }
}












