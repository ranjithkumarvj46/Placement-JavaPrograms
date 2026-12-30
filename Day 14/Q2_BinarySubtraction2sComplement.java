import java.util.Scanner;

public class Q2_BinarySubtraction2sComplement {
    static String onesComplement(String s) {
        StringBuilder result = new StringBuilder();
        for (char bit : s.toCharArray())
            result.append(bit == '0' ? '1' : '0');
        return result.toString();
    }

    static String addFixedWidth(String a, String b) {
        int carry = 0;
        StringBuilder result = new StringBuilder();
        for (int i = a.length() - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') + (b.charAt(i) - '0') + carry;
            result.append(sum % 2);
            carry = sum / 2;
        }
        return result.reverse().toString(); // Discard carry beyond fixed width.
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter minuend (binary): ");
        String a = sc.next();
        System.out.print("Enter subtrahend (binary): ");
        String b = sc.next();

        if (!a.matches("[01]+") || !b.matches("[01]+")) {
            System.out.println("Invalid binary input.");
        } else {
            int width = Math.max(a.length(), b.length());
            a = String.format("%" + width + "s", a).replace(' ', '0');
            b = String.format("%" + width + "s", b).replace(' ', '0');

            String twos = addFixedWidth(onesComplement(b),
                                        "0".repeat(width - 1) + "1");
            String difference = addFixedWidth(a, twos);

            System.out.println("2's complement of subtrahend = " + twos);
            System.out.println("Difference (fixed-width result) = " + difference);
            System.out.println("Note: A leading 1 means a negative result in signed "
                    + "two's-complement representation.");
        }
        sc.close();
    }
}