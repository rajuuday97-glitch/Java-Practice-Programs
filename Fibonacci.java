import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        long a = 0, b = 1;

        if (n <= 0 || n > 92) {
            System.out.println("Enter between 1 and 92 terms.");
        } else {
            System.out.println("Fibonacci Series:");

            for (int i = 0; i < n; i++) {
                System.out.print(a + " ");

                long next = a + b;
                a = b;
                b = next;
            }
            System.out.println();
        }

        sc.close();
    }
}

