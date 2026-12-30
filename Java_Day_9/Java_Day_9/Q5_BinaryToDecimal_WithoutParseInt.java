import java.util.Scanner;

class Q5_BinaryToDecimal_WithoutParseInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.next();

        long decimal = 0;
        boolean valid = binary.matches("[01]+");

        if (!valid) {
            System.out.println("Invalid binary number.");
        } else {
            for (int i = 0; i < binary.length(); i++) {
                decimal = decimal * 2 + (binary.charAt(i) - '0');
            }
            System.out.println("Decimal: " + decimal);
        }
        sc.close();
    }
}
