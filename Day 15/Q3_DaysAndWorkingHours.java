import java.util.Scanner;

public class Q3_DaysAndWorkingHours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day number (1=Monday ... 7=Sunday): ");
        int day = sc.nextInt();

        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekday: Working hours are 9:00 AM to 5:00 PM.");
                break;
            case 6:
                System.out.println("Saturday: Working hours are 9:00 AM to 1:00 PM.");
                break;
            case 7:
                System.out.println("Sunday: Holiday.");
                break;
            default:
                System.out.println("Invalid day number.");
        }
        sc.close();
    }
}
