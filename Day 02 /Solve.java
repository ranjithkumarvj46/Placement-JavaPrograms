import java.util.Scanner;

class Solve {
    Main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x value: ");
        int x = sc.nextInt();

        System.out.print("Enter n value: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print((int)Math.pow(x, i) + " ");
        }
    }

    public static void main(String[] args) {
        Main obj = new Main();
    }
}
