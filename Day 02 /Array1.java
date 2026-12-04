import java.util.Scanner;

class Array1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

        System.out.println("Enter 5 array elements:");

        // Getting input from user
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        // Printing array elements
        System.out.println("Array elements are:");

        for (int i = 0; i < 5; i++) {
            System.out.println(a[i]);
        }

        sc.close();
    }
}