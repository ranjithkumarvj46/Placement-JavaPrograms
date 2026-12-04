class TypePromotion {
    public static void main(String[] args) {

        byte a = 10, b = 20;
        Object x = a + b;

        System.out.println(x);
        System.out.println(x.getClass().getSimpleName());

        char c = 'A';
        Object y = c + 10;

        System.out.println(y);
        System.out.println(y.getClass().getSimpleName());

        int n = 10;
        n *= 2.5;

        System.out.println(n);

        System.out.println(10 / 3);
        System.out.println(10 / 3.0);

        int big = 16777217;
        float f = big;

        System.out.println(f);
    }
}