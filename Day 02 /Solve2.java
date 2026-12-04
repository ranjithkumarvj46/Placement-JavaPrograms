import java.util.Scanner;

class Solve2 {

    Main(int x, int n) {
        double sum = 0;

        for (int i = 0; i <= n; i++) {
            sum += 1.0 / Math.pow(x, i);
        }

        System.out.println("Sum = " + sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x value: ");
        int x = sc.nextInt();

        System.out.print("Enter n value: ");
        int n = sc.nextInt();

        Main obj = new Main(x, n);
    }
}