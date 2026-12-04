import java.util.Scanner;

class Left1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

        System.out.println("Enter 5 elements:");

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter R:");
        int r = sc.nextInt();

        r = r % 5;

        for (int i = 0; i < r; i++) {
            int temp = a[0];

            for (int j = 0; j < 4; j++) {
                a[j] = a[j + 1];
            }

            a[4] = temp;
        }

        for (int i = 0; i < 5; i++) {
            System.out.print(a[i] + " ");
        }
    }
}