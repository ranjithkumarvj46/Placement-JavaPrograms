
public class IncrementDecrement {
    public static void main(String[] args) {
        int a = 10;

        System.out.println("Initial value: " + a);

        System.out.println("Pre-increment: " + (++a));
        System.out.println("Post-increment: " + (a++));
        System.out.println("After increment: " + a);

        System.out.println("Pre-decrement: " + (--a));
        System.out.println("Post-decrement: " + (a--));
        System.out.println("After decrement: " + a);
    }
}
