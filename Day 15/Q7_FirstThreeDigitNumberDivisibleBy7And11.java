public class Q7_FirstThreeDigitNumberDivisibleBy7And11 {
    public static void main(String[] args) {
        for (int number = 100; number <= 999; number++) {
            if (number % 7 != 0 || number % 11 != 0) continue;
            System.out.println("First number divisible by both 7 and 11: " + number);
            break;
        }
    }
}
