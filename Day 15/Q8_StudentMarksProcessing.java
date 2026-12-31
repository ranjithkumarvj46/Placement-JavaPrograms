import java.util.Scanner;

public class Q8_StudentMarksProcessing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0, count = 0;

        for (int student = 1; student <= 10; student++) {
            System.out.print("Enter marks for student " + student + " (-1 to stop): ");
            int marks = sc.nextInt();

            if (marks == -1) break;
            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks. Skipped.");
                continue;
            }

            total += marks;
            count++;
        }

        if (count == 0) System.out.println("No valid marks entered.");
        else {
            System.out.println("Valid students: " + count);
            System.out.printf("Average marks: %.2f%n", (double) total / count);
        }
        sc.close();
    }
}
