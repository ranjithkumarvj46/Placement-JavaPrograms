import java.util.Scanner;

public class Q5_GradeBasedPerformanceAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter grade (A, B, C, D, F): ");
        char grade = Character.toUpperCase(sc.next().charAt(0));

        switch (grade) {
            case 'A':
                System.out.println("Excellent performance. Keep it up!");
                break;
            case 'B':
                System.out.println("Very good performance. Aim higher!");
                break;
            case 'C':
                System.out.println("Good performance. You can improve.");
                break;
            case 'D':
                System.out.println("Pass. More practice is needed.");
                break;
            case 'F':
                System.out.println("Fail. Review the lessons and try again.");
                break;
            default:
                System.out.println("Invalid grade.");
        }
        sc.close();
    }
}
