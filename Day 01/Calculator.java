class Calculator {

    int add(int a, int b) {
        System.out.println("Two int");
        return a + b;
    }

    double add(double a, double b) {
        System.out.println("Two double");
        return a + b;
    }

    double add(int a, double b) {
        System.out.println("Int and double");
        return a + b;
    }

    int add(int a, int b, int c) {
        System.out.println("Three values");
        return a + b + c;
    }

    int add(int... a) {
        System.out.println("Varargs");
        int sum = 0;
        for (int n : a)
            sum += n;
        return sum;
    }

    double area(double r) {
        return 3.14 * r * r;
    }

    double area(double l, double w) {
        return l * w;
    }

    double area(double b, double h, boolean triangle) {
        return 0.5 * b * h;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(5, 10));
        System.out.println(c.add(5.5, 10.5));
        System.out.println(c.add(5, 10.5));
        System.out.println(c.add(1, 2, 3));
        System.out.println(c.add());

        // add(5, 10L): does not compile because no suitable overload.
        // add('a', 1): selects add(int, int) through char widening.

        System.out.println(c.area(5));
        System.out.println(c.area(5, 10));
        System.out.println(c.area(5, 10, true));
    }
}