import java.nio.file.Files;
import java.nio.file.Path;

public class DayFive {
    public static void main(String[] args) {
        System.out.println("Advent of Code - Day Five");

        String input = fileHelper();
        partOne(input);
    }

    private static String fileHelper() {
        try {
            String content = Files.readString(Path.of("../Inputs/DayFive.txt"));

            return content.trim();
        } catch (Exception ex) {
            System.out.println("Failed to read file with exception: " + ex.getMessage());

            return null;
        }
    }

    private static void partOne(String operationsString) {
        String[] operations = operationsString.split(" ");

        for (int i = 0; i < operations.length; i++) {

        }
    }
}
