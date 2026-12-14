
import java.util.Scanner;
import java.util.Arrays;

public class ArrayStatistics {
    static int calculateSum(int[] arr) {
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        return sum;
    }

    static double calculateAverage(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }

        return (double) calculateSum(arr) / arr.length;
    }

    static int findLargest(int[] arr) {
        int largest = arr[0];

        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
        }

        return largest;
    }

    static int findSmallest(int[] arr) {
        int smallest = arr[0];

        for (int num : arr) {
            if (num < smallest) {
                smallest = num;
            }
        }

        return smallest;
    }

    static void sortArray(int[] arr) {
        Arrays.sort(arr);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("The list is empty.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("\n----- ARRAY STATISTICS -----");

        System.out.printf("%-20s %10d%n", "Sum:", calculateSum(arr));
        System.out.printf("%-20s %10.2f%n", "Average:", calculateAverage(arr));
        System.out.printf("%-20s %10d%n", "Largest:", findLargest(arr));
        System.out.printf("%-20s %10d%n", "Smallest:", findSmallest(arr));

        sortArray(arr);

        System.out.printf("%-20s ", "Sorted Values:");

        for (int num : arr) {
            System.out.printf("%5d", num);
        }

        System.out.println();

        sc.close();
    }
}
