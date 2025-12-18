package Skillbilders;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
public class Exercise_1 
{public static void main(String[] args) {
    int[][] card = new int[5][5];

    int[] min = {1, 16, 31, 46, 61};
    int[] max = {15, 30, 45, 60, 75};

    // Generate each column
    for (int col = 0; col < 5; col++) {
        Set<Integer> usedNumbers = new HashSet<>();

        for (int row = 0; row < 5; row++) {
            int number;

            do {
                number = ThreadLocalRandom.current()
                        .nextInt(min[col], max[col] + 1);
            } while (usedNumbers.contains(number));

            usedNumbers.add(number);
            card[row][col] = number;
        }
    }

    // FREE space
    card[2][2] = 0;

    // Print card
    System.out.println(" B   I   N   G   O");
    System.out.println("--------------------");

    for (int row = 0; row < 5; row++) {
        for (int col = 0; col < 5; col++) {
            if (row == 2 && col == 2) {
                System.out.print("FREE ");
            } else {
                System.out.printf("%-4d", card[row][col]);
            }
        }
        System.out.println();
    }
}

}

