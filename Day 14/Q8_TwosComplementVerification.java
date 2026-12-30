import java.util.Scanner;

public class Q8_TwosComplementVerification {
    static String twosComplement(String binary) {
        StringBuilder flipped = new StringBuilder();
        for (char bit : binary.toCharArray())
            flipped.append(bit == '0' ? '1' : '0');

        StringBuilder result = new StringBuilder();
        int carry = 1;
        for (int i = flipped.length() - 1; i >= 0; i--) {
            int sum = (flipped.charAt(i) - '0') + carry;
            result.append(sum % 2);
            carry = sum / 2;
        }
        return result.reverse().toString(); // Ignore carry beyond fixed width.
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String original = sc.next();

        if (!original.matches("[01]+")) {
            System.out.println("Invalid binary number.");
        } else {
            String complement = twosComplement(original);
            StringBuilder sum = new StringBuilder();
            int carry = 0;

            for (int i = original.length() - 1; i >= 0; i--) {
                int value = (original.charAt(i) - '0')
                          + (complement.charAt(i) - '0') + carry;
                sum.append(value % 2);
                carry = value / 2;
            }
            String verification = sum.reverse().toString();

            System.out.println("2's complement = " + complement);
            System.out.println("Original + 2's complement = " + verification);
            System.out.println("Carry out = " + carry);
            System.out.println("Verified: " + (verification.matches("0+")
                    ? "YES (sum is zero within the fixed bit width)" : "NO"));
        }
        sc.close();
    }
}