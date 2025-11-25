/**
 * Noah Pouliot 2332606
 */
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public abstract class Converter {
    String inputFileName;
    String outputFileName;

    public Converter(String inputFileName, String outputFileName) {
        this.inputFileName = inputFileName;
        this.outputFileName = outputFileName;
    }

    public ArrayList<String> read() throws IOException {
        File file=new File(inputFileName);
        Scanner reader=new Scanner(file);

        ArrayList<String> data=new ArrayList<>();
        while (reader.hasNext()){
            data.add(reader.nextLine());
        }
        reader.close();

        return data;
    }

    public void write(ArrayList<String> data)throws IOException{
        File file=new File(outputFileName);
        PrintWriter printer=new PrintWriter(file);
        for (String result:data)
            printer.println(result);
        printer.close();

    }

    public abstract ArrayList<String> convert(ArrayList<String> input);
}
