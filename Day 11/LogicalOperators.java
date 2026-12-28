
public class LogicalOperators {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        // Logical AND
        System.out.println("AND: " + ((a < b) && (a > 5)));

        // Logical OR
        System.out.println("OR: " + ((a > b) || (b > 10)));

        // Logical NOT
        System.out.println("NOT: " + (!(a < b)));
    }
}
