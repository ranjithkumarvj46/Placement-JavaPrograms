import java.util.Scanner;

class Binaryaddition {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        int i = a.length() - 1;
        int j = b.length() - 1;

        int c = 0;
        int sum, b1, b2;

        String res = "";

        while (i >= 0 || j >= 0 || c != 0) {

            b1 = (i >= 0) ? a.charAt(i) - '0' : 0;

            b2 = (j >= 0) ? b.charAt(j) - '0' : 0;

            sum = b1 + b2 + c;

            c = sum / 2;

            sum = sum % 2;

            res = sum + res;

            i--;
            j--;
        }

        System.out.println("Binary Addition: " + res);

        sc.close();
    }
}