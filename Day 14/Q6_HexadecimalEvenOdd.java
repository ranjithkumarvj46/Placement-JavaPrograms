import java.util.Scanner;

public class Q6_HexadecimalEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.next().trim();

        if (hex.startsWith("0x") || hex.startsWith("0X"))
            hex = hex.substring(2);

        if (!hex.matches("[0-9a-fA-F]+")) {
            System.out.println("Invalid hexadecimal number.");
        } else {
            char last = Character.toUpperCase(hex.charAt(hex.length() - 1));
            int lastDigit = Character.digit(last, 16);

            // In base 16, parity is determined only by the last digit.
            System.out.println(hex + " represents an " +
                    (lastDigit % 2 == 0 ? "EVEN" : "ODD") + " value.");
        }
        sc.close();
    }
}