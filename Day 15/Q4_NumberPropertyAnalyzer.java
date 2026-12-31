import java.util.Scanner;

public class Q4_NumberPropertyAnalyzer {
    static boolean isPalindrome(int n) {
        if (n < 0) return false;
        int original = n, reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + n % 10;
            n /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        System.out.println("1. Positive or negative");
        System.out.println("2. Even or odd");
        System.out.println("3. Divisible by 5");
        System.out.println("4. Palindrome");
        System.out.print("Choose an option: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                if (number > 0) System.out.println("Positive");
                else if (number < 0) System.out.println("Negative");
                else System.out.println("Zero");
                break;
            case 2:
                System.out.println(number % 2 == 0 ? "Even" : "Odd");
                break;
            case 3:
                System.out.println(number % 5 == 0 ? "Divisible by 5" : "Not divisible by 5");
                break;
            case 4:
                System.out.println(isPalindrome(number) ? "Palindrome" : "Not a palindrome");
                break;
            default: System.out.println("Invalid choice.");
        }
        sc.close();
    }
}
