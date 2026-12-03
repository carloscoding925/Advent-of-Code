import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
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
        List<Character> charsList = List.of('r', 'o', 'y', 'g', 'b', 'v');
        HashMap<Character, Integer> countMap = new HashMap<>();

        for (char chars : charsList) {
            countMap.put(chars, occurenceCounter(input, chars));
        }

        StringBuilder sb = new StringBuilder();
        char curr = 'r';

        for (int i = 0; i < input.length(); i++) {
            char next = findNextFurthest(curr, countMap);
            sb.append(next);

            curr = next;
        }

        char startChar = 'r';
        long distance = 0;

        for (char c : sb.toString().toCharArray()) {
            int calcDist = distanceHelper(startChar, c);
            distance = distance + calcDist;

            startChar = c;
        }

        System.out.println("Total Distance: " + distance);
    }

    private static char findNextFurthest(char current, HashMap<Character, Integer> occurences) {
        List<Character> charsList = List.of('r', 'o', 'y', 'g', 'b', 'v');

        int currIndex = charsList.indexOf(current);
        char curr = current;

        for (int i = 0; i < charsList.size(); i++) {
            if (occurences.get(curr) != 0) {
                occurences.put(curr, occurences.get(curr) - 1);
                return curr;
            }
            else {
                currIndex = currIndex - 1;
                if (currIndex < 0) {
                    currIndex = currIndex + 6;
                }

                curr = charsList.get(currIndex);
            }
        }

        return 'x';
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

        return calc;
    }

    private static int occurenceCounter(String input, char check) {
        int counter = 0;

        for (char c : input.toCharArray()) {
            if (c == check) {
                counter++;
            }
        }

        return counter;
    }
}
