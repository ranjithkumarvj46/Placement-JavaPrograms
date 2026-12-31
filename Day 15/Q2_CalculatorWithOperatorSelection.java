import java.util.Scanner;

public class Q2_CalculatorWithOperatorSelection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.print("Enter operator (+, -, *, /, %): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+': System.out.println("Result: " + (a + b)); break;
            case '-': System.out.println("Result: " + (a - b)); break;
            case '*': System.out.println("Result: " + (a * b)); break;
            case '/':
                if (b == 0) System.out.println("Division by zero is not allowed.");
                else System.out.println("Result: " + ((double) a / b));
                break;
            case '%':
                if (b == 0) System.out.println("Modulo by zero is not allowed.");
                else System.out.println("Result: " + (a % b));
                break;
            default: System.out.println("Invalid operator.");
        }
        sc.close();
    }
}
