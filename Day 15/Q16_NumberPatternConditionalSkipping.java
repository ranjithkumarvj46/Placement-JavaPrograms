import java.util.Scanner;

public class Q16_NumberPatternConditionalSkipping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j % 2 == 0) continue;
                System.out.print(j + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
