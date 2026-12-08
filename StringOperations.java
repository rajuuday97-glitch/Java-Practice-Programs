import java.util.Locale;
import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.println("Length = " + str.length());
        System.out.println("Uppercase = " + str.toUpperCase(Locale.ROOT));
        System.out.println("Lowercase = " + str.toLowerCase(Locale.ROOT));

        String reverse = new StringBuilder(str).reverse().toString();

        System.out.println("Reverse = " + reverse);

        int vowels = 0;

        for (char ch : str.toLowerCase(Locale.ROOT).toCharArray()) {
            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                vowels++;
            }
        }

        System.out.println("Vowels = " + vowels);

        if (str.equalsIgnoreCase(reverse)) {
            System.out.println("Palindrome String");
        } else {
            System.out.println("Not a Palindrome String");
        }

        sc.close();
    }
}

