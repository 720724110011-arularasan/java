import java.util.Scanner;

class Q4_BinaryAddition_Overflow {
    static boolean valid(String s) {
        return s.matches("[01]+");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter fixed bit size: ");
        int bits = sc.nextInt();
        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();

        if (bits <= 0 || !valid(a) || !valid(b) ||
            a.length() > bits || b.length() > bits) {
            System.out.println("Invalid input or number exceeds the bit size.");
        } else {
            a = String.format("%" + bits + "s", a).replace(' ', '0');
            b = String.format("%" + bits + "s", b).replace(' ', '0');

            int carry = 0;
            String result = "";
            for (int i = bits - 1; i >= 0; i--) {
                int sum = (a.charAt(i) - '0') + (b.charAt(i) - '0') + carry;
                result = (sum % 2) + result;
                carry = sum / 2;
            }

            System.out.println("Sum (" + bits + " bits): " + result);
            System.out.println(carry == 1 ? "Overflow occurred." : "No overflow.");
        }
        sc.close();
    }
}
