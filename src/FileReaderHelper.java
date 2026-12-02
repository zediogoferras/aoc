import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileReaderHelper {
    public static List<String> readDayOneFile() {
        File myObj = new File("inputs/input0.txt");
        List<String> result = new ArrayList<>();
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                result.add(data);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        return result;
    }

    public static String readDayTwoFile() {
        File myObj = new File("inputs/input1.txt");
        String result = "";
        try (Scanner myReader = new Scanner(myObj)) {
            result = myReader.nextLine();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        return result;
    }
}
