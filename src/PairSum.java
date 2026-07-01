
import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt for array size
        System.out.print("Enter the array size: ");
        int size = input.nextInt();

        int[] numbers = new int[size];

        // Accept array elements
        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = input.nextInt();
        }

        // Prompt for target sum
        System.out.print("Enter the Target Sum: ");
        int target = input.nextInt();

        boolean found = false;

        // Brute Force (Nested Loop) Search
        for (int i = 0; i < size - 1; i++) {
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\nPair Found!");
                    System.out.println("Index 1: " + i);
                    System.out.println("Index 2: " + j);
                    System.out.println("Value 1: " + numbers[i]);
                    System.out.println("Value 2: " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + target);

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("\nNo pair of numbers found whose sum equals the target value.");
        }

        input.close();
    }
}