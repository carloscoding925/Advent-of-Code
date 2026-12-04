import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DayFour {
    public static void main(String[] args) {
        System.out.println("Advent of Code - Day Four");

        List<String> input = fileHelper();
        partOne(input);
    }

    private static List<String> fileHelper() {
        try {
            List<String> input = Files.readAllLines(Path.of("../Inputs/DayFour.txt"));

            return input;
        } catch (Exception ex) {
            System.out.println("Failed to read file with exception: " + ex);

            return List.of();
        }
    }

    private static void partOne(List<String> barcodes) {

    }
}
