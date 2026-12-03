import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DayTwo {
    public static void main(String[] args) {
        System.out.println("Advent of Code - Day Two");

        String input = fileHelper();
        partOne(input);
        partTwo(input);
    }

    private static String fileHelper() {
        try {
            String content = Files.readString(Path.of("../Inputs/DayTwo.txt"));

            return content.trim();
        } catch (Exception ex) {
            System.out.println("Failed to read file with exception: " + ex.toString());

            return null;
        }
    }

    private static int distanceHelper(char current, char next) {
        List<Character> charsList = List.of('r', 'o', 'y', 'g', 'b', 'v');

        if (current == next) {
            return 6;
        }

        int currIndex = charsList.indexOf(current);
        int nextIndex = charsList.indexOf(next);

        int calc = nextIndex - currIndex;

        if (calc <= 0) {
            calc = calc + 6;
        }

        System.out.println("Distance between " + current + " and " + next + " is: " + calc);

        return calc;
    }

    private static void partOne(String input) {
        char startChar = 'r';
        long distance = 0;

        for (char c : input.toCharArray()) {
            int calcDist = distanceHelper(startChar, c);
            distance = distance + calcDist;

            startChar = c;
        }

        System.out.println("Total Distance: " + distance);
    }

    private static void partTwo(String input) {

    }
}
