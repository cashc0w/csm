/**
 * Noah Pouliot 2332606
 */
import java.util.ArrayList;

public class KmToMeters extends Converter{
    public KmToMeters(String inputFileName, String outputFileName) {
        super(inputFileName, outputFileName);
    }

    @Override
    public ArrayList<String> convert(ArrayList<String> input) {
        ArrayList<String> output = new ArrayList<>(input.size());
        double number=1;
        for (String data : input) {
            try {
                number = Double.parseDouble(data);
                //System.out.println("Converted double: " + number);

            } catch (NumberFormatException e) {
                System.out.println("Invalid double input");
            }

            output.add(String.valueOf(number*1000));
        }

        return output;
    }
}
