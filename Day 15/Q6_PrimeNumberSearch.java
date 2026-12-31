import java.util.Scanner;

public class Q6_PrimeNumberSearch {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting and ending limits: ");
        int start = sc.nextInt();
        int end = sc.nextInt();

        if (start > end) {
            System.out.println("Starting limit must not exceed ending limit.");
            sc.close();
            return;
        }

        System.out.println("Prime numbers:");
        for (int n = start; ; n++) {
            if (n > end) break;
            if (!isPrime(n)) continue;
            System.out.print(n + " ");
        }
        System.out.println();
        sc.close();
    }
}
