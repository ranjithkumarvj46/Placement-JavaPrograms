import java.util.Scanner;

public class Q10_PasswordValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String correctPassword = "Java@123";
        boolean success = false;

        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter password (attempt " + attempt + " of 3): ");
            String entered = sc.nextLine();

            if (entered.equals(correctPassword)) {
                System.out.println("Correct password. Login successful.");
                success = true;
                break;
            }
            System.out.println("Incorrect password.");
        }

        if (!success) System.out.println("Three unsuccessful attempts. Access denied.");
        sc.close();
    }
}
