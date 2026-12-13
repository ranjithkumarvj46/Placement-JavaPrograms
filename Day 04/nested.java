import java.util.Arrays;

class nested {

    static boolean areSheetsEqual(Object a[][], Object b[][]) {

        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object grid[][]) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object a[][] = {
            {"Java", 10, new Object[]{20, 30}}
        };

        Object b[][] = {
            {"Java", 10, new Object[]{20, 30}}
        };

        System.out.println(areSheetsEqual(a, b));

        System.out.println(sheetDigest(a));
        System.out.println(sheetDigest(b));
    }
}