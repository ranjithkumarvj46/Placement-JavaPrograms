import java.util.Scanner;

public class Q7_DecimalBinaryConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal number: ");
        long number = sc.nextLong();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
        } else {
            long n = number;
            StringBuilder binary = new StringBuilder();
            int current = 0, maximum = 0;

            if (n == 0) binary.append('0');
            while (n > 0) {
                int bit = (int)(n % 2);
                binary.append(bit);
                if (bit == 1) {
                    current++;
                    maximum = Math.max(maximum, current);
                } else {
                    current = 0;
                }
                n /= 2;
            }

            System.out.println("Binary = " + binary.reverse());
            System.out.println("Maximum consecutive 1s = " + maximum);
        }
        sc.close();
    }
}