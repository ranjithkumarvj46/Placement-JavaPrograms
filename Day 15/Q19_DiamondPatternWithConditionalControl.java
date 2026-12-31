import java.util.Scanner;

public class Q19_DiamondPatternWithConditionalControl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows for the upper half: ");
        int rows = sc.nextInt();

        for (int i = 1; i <= 2 * rows - 1; i++) {
            int stars = (i <= rows) ? i : 2 * rows - i;
            int spaces = rows - stars;

            for (int s = 1; s <= spaces; s++) System.out.print(" ");
            for (int j = 1; j <= 2 * rows - 1; j++) {
                if (j <= spaces || j > spaces + 2 * stars - 1) continue;
                if ((j - spaces) % 2 == 0) continue;
                System.out.print("*");
            }
            System.out.println();
            if (i == 2 * rows - 1) break;
        }
        sc.close();
    }
}
