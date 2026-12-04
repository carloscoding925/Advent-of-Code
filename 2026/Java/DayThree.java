import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DayThree {
    public static void main(String[] args) {
        System.out.println("Advent of Code - Day Three");

        partOne();
    }

    private static List<String> fileHelper() {
        try {
            List<String> lines = Files.readAllLines(Path.of("../Inputs/DayThree.txt"));

            return lines;
        } catch (Exception ex) {
            System.out.println("Failed to read file with exception: " + ex);

            return List.of();
        }
    }

    private static void partOne() {
        List<String> input = fileHelper();

        int squareCount = 0;

        for (int i = 0; i < input.size(); i++) {
            for (int j = 0; j < input.get(i).length(); j++) {
                if (input.get(i).charAt(j) == '#') {
                    squareCount = squareCount + squareChecker(input, i, j);
                }
            }
        }

        System.out.println("Square Count: " + squareCount);
    }

    private static int squareChecker(List<String> grid, int row, int col) {
        final int MAX_WIDTH_SIZE = grid.get(0).length();
        final int MAX_HEIGHT_SIZE = grid.size();

        if (row == MAX_HEIGHT_SIZE - 1 || col == MAX_WIDTH_SIZE - 1) {
            return 0;
        }

        int numSquares = 0;

        for (int i = col + 1; i < MAX_WIDTH_SIZE; i++) {
            int distance = i - col;

            if (grid.get(row).charAt(i) == '#') {
                if (row + distance >= MAX_HEIGHT_SIZE || col + distance >= MAX_WIDTH_SIZE) {
                    return numSquares;
                }

                if (grid.get(row + distance).charAt(col) == '#') {
                    if (grid.get(row + distance).charAt(col + distance) == '#') {
                        numSquares++;
                        distance++;
                    }
                }
            }
            else {
                distance++;
            }
        }

        return numSquares;
    }
}
