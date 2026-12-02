import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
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
        HashMap<Integer, Integer> countMap = new HashMap<>();

        for (int num : fileInts) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        List<Integer> sorted = new ArrayList<>(countMap.keySet());
        sorted.sort((a, b) -> countMap.get(b) - countMap.get(a));

        long result = 1;
        for (int i = 0; i < 3; i++) {
            result = result * sorted.get(i);
        }

        System.out.println("Part 1 Result: " + result);
    }

    private static void partTwo() {
        int[] fileInts = fileHelper();
        HashMap<Integer, Integer> countMap = new HashMap<>();

        for (int num : fileInts) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        List<Integer> sorted = new ArrayList<>(countMap.keySet());
        sorted.sort((a, b) -> countMap.get(a) - countMap.get(b));

        long result = 1;
        for (int i = 0; i < 3; i++) {
            result = result * sorted.get(i);
        }

        System.out.println("Part 2 Result: " + result);
    }
}
