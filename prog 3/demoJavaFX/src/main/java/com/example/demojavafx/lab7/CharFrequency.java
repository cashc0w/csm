/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab7;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CharFrequency {
    public static void main(String[] args) {
        Scanner userScanner = new Scanner(System.in);

        System.out.println("Enter text file name: ");
        String inputFileName = userScanner.nextLine().trim();

        Map<Character,Integer> charCount=new HashMap<>();//The keys will be every character in the text file, keys can only be present once in the map, value will be used to keep count of frequency of the character

        try {
            File inputFile = new File(inputFileName);
            FileInputStream inputByteFile = new FileInputStream(inputFile);

            int b = inputByteFile.read();

            while (b != -1) {
                Character c=(char)b;
                if(charCount.containsKey(c))
                    charCount.put(c,charCount.get(c)+1);//Increase the count stored as a value in the HashMap
                charCount.putIfAbsent(c,1);
                b = inputByteFile.read();
            }
            System.out.println("Frequencies of characters:\n"+charCount);
        } catch (IOException ex) {
            System.out.println("Given file is wrong.");
        }

    }
}
