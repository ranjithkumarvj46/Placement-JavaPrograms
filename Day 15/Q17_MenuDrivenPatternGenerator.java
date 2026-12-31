import java.util.Scanner;

public class Q17_MenuDrivenPatternGenerator {
    static void rightTriangle(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    static void invertedTriangle(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    static void hollowSquare(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++)
                System.out.print((i == 1 || i == n || j == 1 || j == n) ? "* " : "  ");
            System.out.println();
        }
    }

    static void numberPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print(j);
            for (int j = i - 1; j >= 1; j--) System.out.print(j);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\\n1. Right-angled triangle");
            System.out.println("2. Inverted right-angled triangle");
            System.out.println("3. Hollow square");
            System.out.println("4. Number pyramid");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            if (choice == 5) {
                System.out.println("Program ended.");
                break;
            }
            System.out.print("Enter size/rows: ");
            int n = sc.nextInt();

            switch (choice) {
                case 1: rightTriangle(n); break;
                case 2: invertedTriangle(n); break;
                case 3: hollowSquare(n); break;
                case 4: numberPyramid(n); break;
                default: System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
