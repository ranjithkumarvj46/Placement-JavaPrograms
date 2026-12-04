import java.util.Scanner;

class Kbetsets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int count = 0;

        for (int i = 1; i < n; i++) {
            int num = i;
            int ones = 0;

            while (num > 0) {
                if (num % 2 == 1) {
                    ones++;
                }

                num = num / 2;
            }

            if (ones == k) {
                count++;
            }
        }

        System.out.println(count);
    }
}