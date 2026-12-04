class program {

    static long toPaise(String r) {
        String[] a = r.split("\\.");
        long rupees = Long.parseLong(a[0]);
        long paise = a.length > 1
                ? Long.parseLong((a[1] + "00").substring(0, 2)) : 0;

        return rupees * 100 + paise;
    }

    static long applyDiscount(long p, int percent) {
        return (p * (100 - percent) + 50) / 100;
    }

    static long addGst(long p, int rate) {
        return (p * (100 + rate) + 50) / 100;
    }

    static String format(long p) {
        return "Rs. " + (p / 100) + "." +
               String.format("%02d", p % 100);
    }

    public static void main(String[] args) {
        long a = toPaise("0.10");
        long b = toPaise("0.20");

        System.out.println(format(a + b));

        long total = toPaise("100.00")
                   + toPaise("200.00")
                   + toPaise("300.00");

        total = applyDiscount(total, 12);
        total = addGst(total, 18);

        System.out.println(format(total));
    }
}