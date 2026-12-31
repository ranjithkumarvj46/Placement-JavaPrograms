public class Q20_NumberCombinationGenerator {
    public static void main(String[] args) {
        int displayed = 0;

        outer:
        for (int a = 1; a <= 5; a++) {
            for (int b = 1; b <= 5; b++) {
                if (b == a) continue;
                for (int c = 1; c <= 5; c++) {
                    if (c == a || c == b) continue;
                    if ((a + b + c) % 2 == 0) continue;

                    System.out.println("" + a + b + c);
                    displayed++;
                    if (displayed == 10) break outer;
                }
            }
        }
    }
}
