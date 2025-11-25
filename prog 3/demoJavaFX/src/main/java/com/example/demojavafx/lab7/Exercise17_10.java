/**
 * Noah Pouliot 2332606
 */
package com.example.demojavafx.lab7;

import java.io.*;

public class Exercise17_10 {
    public static void main(String[] args) throws Exception {
        //System.out.println(args[0]+args[1]);

        try {
            File bigFile = new File(args[0]);
            BufferedInputStream bufferedReader=new BufferedInputStream(new FileInputStream(bigFile));

            int lenght=bufferedReader.available();//System.out.println(lenght);
            int numberOfFiles=Integer.parseInt(args[1]);

            int endChecker= bufferedReader.read();
            for (int i=1;i<=numberOfFiles;i++){
                File smallFile=new File(args[0]+"."+i);//Ceates every file SourceFile.n
                BufferedOutputStream bufferedWriter=new BufferedOutputStream(new FileOutputStream(smallFile));
                //Writing on these files a fraction of the big file
                bufferedWriter.write(endChecker);
                for(int b:bufferedReader.readNBytes((lenght/numberOfFiles)-1))//
                    bufferedWriter.write(b);

                endChecker= bufferedReader.read();

                if(endChecker!=-1 && i==numberOfFiles)//check if all data has been transferred when on the last SourceFile.n
                    while(endChecker!=-1) { //if not, add every last byte
                        bufferedWriter.write(endChecker);
                        endChecker=bufferedReader.read();
                    }
                bufferedWriter.close();//save data to file
            }
            System.out.println("success");
        } catch (IOException ex) {
            System.out.println("Given file are wrong.");
        }
    }
}












