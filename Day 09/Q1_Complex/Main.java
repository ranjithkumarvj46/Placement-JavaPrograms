import java.util.Scanner;
class Complex {
    int real, imag;
    Complex() { this(0, 0); }
    Complex(int r, int i) { real = r; imag = i; }
    Complex add(Complex c) {
        return new Complex(this.real + c.real, this.imag + c.imag);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Complex a = new Complex(sc.nextInt(), sc.nextInt());
        Complex b = new Complex(sc.nextInt(), sc.nextInt());
        Complex sum = a.add(b);
        System.out.println(sum.real + " " + sum.imag);
    }
}
