import java.nio.file.Files;
import java.nio.file.Path;

public class DayTwo {
    public static void main(String[] args) {
        System.out.println("Advent of Code - Day Two");

        String input = fileHelper();
        partOne(input);
    }

    private static String fileHelper() {
        try {
            String content = Files.readString(Path.of("../Inputs/DayTwo.txt"));

            return content;
        } catch (Exception ex) {
            System.out.println("Failed to read file with exception: " + ex.toString());

            return null;
        }
    }

    private static void partOne(String input) {

    }
}
