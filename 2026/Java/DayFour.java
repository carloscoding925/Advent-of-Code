import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class DayFour {
    public static void main(String[] args) {
        System.out.println("Advent of Code - Day Four");

        List<String> input = fileHelper();
        partOne(input);
        partTwo(input);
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
        int totalInstructionsNum = 0;

        for (String code : barcodes) {
            totalInstructionsNum = totalInstructionsNum + solveBarcode(code);
        }

        System.out.println("Minimum required instructions: " + totalInstructionsNum);
    }

    private static void partTwo(List<String> barcodes) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < barcodes.size(); i++) {
            String next = barcodes.get(i).trim();
            sb.append(next);
        }

        String longCode = sb.toString();

        int result = solveBarcode(longCode);

        System.out.println("Minimum required instructions: " + result);
    }

    private static int solveBarcode(String code) {
        for (int size = 1; size <= code.length(); size++) {
            char[] substring = new char[size];
            Arrays.fill(substring, '?');

            boolean isEqual = true;
            for (int i = 0; i < code.length() && isEqual; i++) {
                char c = code.charAt(i);

                if (c == '?') {
                    continue;
                }

                if (substring[i % size] == '?') {
                    substring[i % size] = c;
                }
                else if (substring[i % size] != c) {
                    isEqual = false;
                }
            }

            if (isEqual) {
                return substring.length;
            }
        }

        return 0;
    }
}
