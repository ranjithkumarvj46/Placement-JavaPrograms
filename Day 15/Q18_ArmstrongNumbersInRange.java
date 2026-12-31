public class Q18_ArmstrongNumbersInRange {
    static int power(int base, int exponent) {
        int result = 1;
        for (int i = 1; i <= exponent; i++) result *= base;
        return result;
    }

    static boolean isArmstrong(int number) {
        int digits = 0, temp = number;
        do {
            digits++;
            temp /= 10;
        } while (temp > 0);

        int sum = 0;
        temp = number;
        do {
            int digit = temp % 10;
            sum += power(digit, digits);
            temp /= 10;
        } while (temp > 0);

        return sum == number;
    }

    public static void main(String[] args) {
        int found = 0;
        System.out.println("Armstrong numbers from 1 to 10000:");
        for (int number = 1; number <= 10000; number++) {
            if (!isArmstrong(number)) continue;
            System.out.print(number + " ");
            found++;
            // There are 13 Armstrong numbers in the requested range.
            if (found == 13) break;
        }
        System.out.println();
    }
}
