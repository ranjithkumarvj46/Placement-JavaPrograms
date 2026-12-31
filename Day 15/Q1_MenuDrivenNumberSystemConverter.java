import java.util.Scanner;

public class Q1_MenuDrivenNumberSystemConverter {
    static String toBase(int number, int base) {
        if (number == 0) return "0";
        String digits = "0123456789ABCDEF";
        String result = "";
        boolean negative = number < 0;
        long n = Math.abs((long) number);

        while (n > 0) {
            int remainder = (int) (n % base);
            result = digits.charAt(remainder) + result;
            n /= base;
        }
        return negative ? "-" + result : result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int number = sc.nextInt();

        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");
        System.out.print("Choose conversion: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1: System.out.println("Binary: " + toBase(number, 2)); break;
            case 2: System.out.println("Octal: " + toBase(number, 8)); break;
            case 3: System.out.println("Hexadecimal: " + toBase(number, 16)); break;
            default: System.out.println("Invalid choice.");
        }
        sc.close();
    }
}
