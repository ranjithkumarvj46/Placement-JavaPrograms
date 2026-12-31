public class Q9_IdentifySpecialNumbers {
    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        int found = 0;
        for (int number = 1; number <= 1000; number++) {
            if (digitSum(number) % 5 != 0) continue;
            System.out.println(number);
            found++;
            if (found == 5) break;
        }
    }
}
