import java.util.Scanner;

class Stock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int pairs = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] != -1) {
                int count = 1;

                for (int j = i + 1; j < n; j++) {
                    if (a[i] == a[j]) {
                        count++;
                        a[j] = -1;
                    }
                }

                pairs += count / 2;
            }
        }

        System.out.println(pairs);
    }
}
