
public class  octaltohexadecimal{
    public static void main(String[] args) {

        String octal = "125";

        int decimal = Integer.parseInt(octal, 8);

        String hexadecimal = Integer.toHexString(decimal);

        System.out.println("Octal: " + octal);
        System.out.println("Hexadecimal: " + hexadecimal.toUpperCase());
    }
}
