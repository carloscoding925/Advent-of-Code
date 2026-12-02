import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class DayOne {
    public static void main(String[] args) {
        System.out.println("Advent of Code - Day One");

        partOne();
        partTwo();
    }

    private static int[] fileHelper() {
        try {
            List<String> input = Files.readAllLines(Path.of("../Inputs/DayOne.txt"));
            int[] integerArray = new int[input.size()];

            for (int i = 0; i < input.size(); i++) {
                integerArray[i] = Integer.parseInt(input.get(i));
            }

            return integerArray;
        } catch (Exception ex) {
            System.out.println("Failed to read in file with exception: " + ex.toString());

            return new int[0];
        }
    }

    private static void partOne() {
        int[] fileInts = fileHelper();
    }

    private static void partTwo() {
        int[] fileInts = fileHelper();
    }
}
