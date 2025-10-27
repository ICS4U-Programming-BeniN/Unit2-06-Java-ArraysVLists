import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Compares arrays and lists by reading integers from files,
 * sorting them, and calculating mean and median.
 *
 * @author Beni Nkongolo
 * @version 1.0
 * @since 2025-10-23
 */

public final class ArraysVLists {

    private ArraysVLists() { } // hide constructor
    /**
     * Makes 10 random numbers, and lists them to the user.
     * The user then asks for a number and it finds it in the array.
     * @param args Command-line arguments (not used).
     */
    public static void main(final String[] args) {
        // List of file names to read
        String[] fileNames = {"Unit2-06-set1.txt",
                "Unit2-06-set2.txt", "Unit2-06-set3.txt"};

        for (String fileName : fileNames) {
            System.out.println("\n--- Reading file: " + fileName + " ---");

            ArrayList<Integer> numbersList = new ArrayList<>();

            // Read integers from file
            try (Scanner fileReader = new Scanner(new File(fileName))) {
                while (fileReader.hasNextInt()) {
                    numbersList.add(fileReader.nextInt());
                }
            } catch (FileNotFoundException e) {
                System.out.println("Error: Could not find file " + fileName);
                continue; // skip to next file
            }

            // Check if file was empty
            if (numbersList.isEmpty()) {
                System.out.println("Warning: File " + fileName + " is empty.");
                continue;
            }

            // Convert ArrayList to array
            int[] numbersArray = new int[numbersList.size()];
            for (int i = 0; i < numbersList.size(); i++) {
                numbersArray[i] = numbersList.get(i);
            }

            // Display numbers before sorting
            System.out.println("Numbers from file:");
            for (int num : numbersArray) {
                System.out.println(num);
            }

            // Sort the array
            Arrays.sort(numbersArray);

            // Display sorted array
            System.out.println("\nSorted numbers:");
            for (int num : numbersArray) {
                System.out.print(num + " ");
            }
            System.out.println();

            // Calculate mean and median
            double mean = calcMean(numbersArray);
            double median = calcMedian(numbersArray);

            // Display results
            System.out.printf("\nMean: %.2f%n", mean);
            System.out.printf("Median: %.2f%n", median);
        }
    }

    /**
     * Calculates the mean (average) of an integer array.
     * @return The mean value.
     * @param numbers The array of integers.
     */
    public static double calcMean(final int[] numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return (double) sum / numbers.length;
    }

    /**
     * Calculates the median of an integer array.
     * Assumes array is already sorted.
     * @return The median value.
     * @param numbers The array of integers.
     */
    public static double calcMedian(final int[] numbers) {
        int n = numbers.length;
        if (n % 2 == 0) {
            // Even number of elements: average the two middle ones
            return (numbers[n / 2 - 1] + numbers[n / 2]) / 2.0;
        } else {
            // Odd number of elements: take the middle one
            return numbers[n / 2];
        }
    }
}
