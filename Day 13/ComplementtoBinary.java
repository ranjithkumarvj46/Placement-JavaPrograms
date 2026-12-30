
public class ComplementtoBinary {
    public static void main(String[] args) {

        int num = -56;

        int ones = ~num;
        int twos = ones + 1;

        System.out.println("1's Complement: "
            + String.format("%8s", Integer.toBinaryString(ones & 255)).replace(' ', '0'));

        System.out.println("2's Complement: "
            + String.format("%8s", Integer.toBinaryString(twos & 255)).replace(' ', '0'));
    }
}
