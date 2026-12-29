import java.util.Scanner;

public class decimalhex {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        String hex = "";

        while (n > 0) {

            int rem = n % 16;

            if (rem < 10) {
                hex = (char)(rem + '0') + hex;
            } else {
                hex = (char)(rem - 10 + 'A') + hex;
            }

            n = n / 16;
        }

        System.out.println("Hexadecimal number: " + hex);

        sc.close();
    }
}