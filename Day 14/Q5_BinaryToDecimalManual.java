import java.util.Scanner;

public class Q5_BinaryToDecimalManual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.next();

        if (!binary.matches("[01]+")) {
            System.out.println("Invalid binary number.");
        } else {
            long decimal = 0;
            boolean overflow = false;

            for (int i = 0; i < binary.length(); i++) {
                int bit = binary.charAt(i) - '0';
                if (decimal > (Long.MAX_VALUE - bit) / 2) {
                    overflow = true;
                    break;
                }
                decimal = decimal * 2 + bit;
            }

            if (overflow)
                System.out.println("Value is too large for Java long.");
            else
                System.out.println("Decimal = " + decimal);
        }
        sc.close();
    }
}