import java.util.Scanner;

class Rotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int d = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        d = d % n;

        for (int i = 0; i < n; i++) {
            System.out.print(a[(i + d) % n] + " ");
        }
    }
}