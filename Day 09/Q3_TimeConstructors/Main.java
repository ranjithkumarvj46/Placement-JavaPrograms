import java.util.Scanner;
class Time {
    int hour, minute;
    Time() { this(0, 0); }
    Time(int hour) { this(hour, 0); }
    Time(int hour, int minute) {
        this.hour = hour;
        this.minute = minute;
    }
    void display() {
        System.out.println(hour + " " + minute);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt(), m = sc.nextInt(), n = sc.nextInt();
        new Time().display();
        new Time(h).display();
        new Time(m, n).display();
    }
}
