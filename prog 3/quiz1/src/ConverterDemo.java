import java.io.File;
import java.io.PrintWriter;

/**
 * Noah Pouliot 2332606
 */


public class ConverterDemo {
    public static void main(String[] args) {
        String fileName1="celsius.txt";
        String fileName2="fahrenheit.txt";
        String fileName3="km.txt";
        String fileName4="meters.txt";

        try {
            File file1=new File(fileName1);
            PrintWriter printer1=new PrintWriter(file1);
            for(int i=-30;i<=40;i+=10)
                printer1.println(i);
            printer1.close();

            File file2=new File(fileName3);
            PrintWriter printer2=new PrintWriter(file2);
            printer2.println("1\n100\n2\n5\n0.5");
            printer2.close();

            Converter celciusConv=new CelsiusToFahrenheit(fileName1,fileName2);
            celciusConv.write(celciusConv.convert(celciusConv.read()));

            Converter kmConv=new KmToMeters(fileName3,fileName4);
            kmConv.write(kmConv.convert(kmConv.read()));

        }catch (Exception x){
            System.out.println("Error, restart program");
        }



    }
}