import java.util.Scanner;

public class Q12_FloydTriangleAndAlternateOddRows {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.println("Floyd's Triangle:");
        int number = 1;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(number++ + " ");
            }
            System.out.println();
        }

        System.out.println("Odd numbers in alternate rows (rows 1, 3, 5, ...):");
        int odd = 1;
        for (int i = 1; i <= rows; i++) {
            if (i % 2 == 0) {
                // Keep row positions, but print no values on even rows.
                System.out.println();
                continue;
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(odd + " ");
                odd += 2;
            }
            System.out.println();
        }
        sc.close();
    }
}
