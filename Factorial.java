import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        long factorial = 1;

        if (num < 0 || num > 20) {
            System.out.println("Enter a number between 0 and 20.");
        } else {
            for (int i = 1; i <= num; i++) {
                factorial = factorial * i;
            }

            System.out.println("Factorial = " + factorial);
        }

        sc.close();
    }
}

