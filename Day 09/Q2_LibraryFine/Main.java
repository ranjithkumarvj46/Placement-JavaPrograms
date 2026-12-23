import java.util.Scanner;
abstract class Item {
    static int count = 0, total = 0;
    final int id;
    Item() { id = ++count; }
    abstract int fine(int days);
}
class Book extends Item {
    int fine(int days) { return days * 2; }
}
class DVD extends Item {
    int fine(int days) { return Math.min(days * 5, 100); }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int type = sc.nextInt(), days = sc.nextInt();
            if (days < 0) {
                System.out.println("Invalid");
                continue;
            }
            Item item = (type == 1) ? new Book() : new DVD();
            int f = item.fine(days);
            System.out.println(f);
            Item.total += f;
        }
        System.out.println(Item.total);
    }
}
