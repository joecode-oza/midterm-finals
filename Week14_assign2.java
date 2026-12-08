package week14_assign2;

import java.util.Scanner;

public class Week14_assign2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] numbers = new int[2][6]; // 2 rows x 6 columns = 12 values

        System.out.println("Enter 12 numbers:");
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 6; col++) {
                numbers[row][col] = scanner.nextInt();
            }
        }

        System.out.print("Enter a number to search: ");
        int target = scanner.nextInt();

        int occurrences = 0;
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 6; col++) {
                if (numbers[row][col] == target) {
                    occurrences++;
                }
            }
        }

        System.out.println("Occurrence/s: " + occurrences);
        scanner.close();
    }
}