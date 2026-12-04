class Printer {

    void print(int x) {
        System.out.println("Integer: " + x);
    }

    void print(long x) {
        System.out.println("Long: " + x);
    }

    void print(double x) {
        System.out.println("Double: " + x);
    }

    void print(char x) {
        System.out.println("Character: " + x);
    }

    void print(String x) {
        System.out.println("String: " + x);
    }

    void print(int[] x) {
        System.out.println("Integer array");
    }

    void print(Object x) {
        System.out.println("Object: " + x);
    }

    void print(String... x) {
        System.out.println("String varargs");
    }

    public static void main(String[] args) {

        Printer p = new Printer();

        short s = 10;
        byte b = 20;
        float f = 5.5f;

        p.print(s); // int
        p.print(b); // int
        p.print(f); // double

        Integer i = 100;
        Character c = 'A';

        p.print(i); // int through unboxing
        p.print(c); // char through unboxing

        p.print("Hello"); // String
        p.print(new int[]{1, 2}); // int array

        p.print("a", "b"); // String varargs
        p.print(new String[]{"a", "b"}); // String array

        // p.print(null) is ambiguous because String and int[] are
        // both applicable reference-type overloads.
    }
}