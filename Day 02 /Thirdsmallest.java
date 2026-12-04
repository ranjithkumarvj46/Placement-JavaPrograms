import java.util.Scanner;
import java.util.Arrays;

class Thirdsmallest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

        System.out.println("Enter 5 elements:");

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        System.out.println("3rd Smallest = " + a[2]);
    }
}