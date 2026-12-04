class SafeMath {

    static long add(int a, int b) {
        return (long) a + b;
    }

    static long multiply(int a, int b) {
        return (long) a * b;
    }

    static byte toByte(int n) {
        if (n < -128 || n > 127)
            throw new ArithmeticException("Byte overflow");

        return (byte) n;
    }

    public static void main(String[] args) {
        System.out.println(add(Integer.MAX_VALUE, 1));

        System.out.println(multiply(100000, 100000));

        try {
            System.out.println(toByte(200));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}