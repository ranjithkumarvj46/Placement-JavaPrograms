import java.util.Scanner;

public class Q4_BinaryAdditionOverflow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter fixed bit size: ");
        int bits = sc.nextInt();

        if (bits < 1 || bits > 63) {
            System.out.println("Bit size must be between 1 and 63.");
            sc.close();
            return;
        }

        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();

        if (!a.matches("[01]+") || !b.matches("[01]+")
                || a.length() > bits || b.length() > bits) {
            System.out.println("Enter valid binary numbers that fit the bit size.");
        } else {
            a = "0".repeat(bits - a.length()) + a;
            b = "0".repeat(bits - b.length()) + b;

            int carry = 0;
            StringBuilder sum = new StringBuilder();
            for (int i = bits - 1; i >= 0; i--) {
                int value = (a.charAt(i) - '0') + (b.charAt(i) - '0') + carry;
                sum.append(value % 2);
                carry = value / 2;
            }

            System.out.println("Fixed-width sum = " + sum.reverse());
            System.out.println("Overflow = " + (carry == 1 ? "YES" : "NO")
                    + " (unsigned carry-out check)");
        }
        sc.close();
    }
}