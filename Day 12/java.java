import java.util.Scanner;

public class java {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        int rem;
        int binary = 0;
        int place = 1;

        while (n > 0) {

            rem = n % 2;

            binary = binary + rem * place;

            n = n / 2;

            place = place * 10;
        }

        System.out.println("Binary number: " + binary);

        sc.close();
    }
}