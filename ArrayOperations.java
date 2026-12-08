import java.util.Scanner;

public class ArrayOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long sum = 0;
        int max = arr[0];
        int min = arr[0];

        System.out.print("Array elements: ");

        for (int num : arr) {
            System.out.print(num + " ");
            sum += num;

            if (num > max) {
                max = num;
            }

            if (num < min) {
                min = num;
            }
        }

        double average = (double) sum / n;

        System.out.println();
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Largest = " + max);
        System.out.println("Smallest = " + min);

        sc.close();
    }
}

