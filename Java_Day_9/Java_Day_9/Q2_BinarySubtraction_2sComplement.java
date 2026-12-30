import java.util.Scanner;

class Q2_BinarySubtraction_2sComplement {
    static String add(String a, String b) {
        int carry = 0;
        String result = "";
        for (int i = a.length() - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') + (b.charAt(i) - '0') + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }
        return result;
    }

    static String complement(String b) {
        String result = "";
        for (int i = 0; i < b.length(); i++)
            result += (b.charAt(i) == '0') ? '1' : '0';
        return add(result, "1".repeat(1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();

        int width = Math.max(a.length(), b.length()) + 1;
        a = String.format("%" + width + "s", a).replace(' ', '0');
        b = String.format("%" + width + "s", b).replace(' ', '0');

        String ones = "";
        for (int i = 0; i < b.length(); i++)
            ones += (b.charAt(i) == '0') ? '1' : '0';

        String twos = add(ones, "0".repeat(width - 1) + "1");
        String sum = add(a, twos);

        // The carry beyond the fixed width is discarded.
        if (a.compareTo(b) >= 0) {
            System.out.println("Difference: " + sum.replaceFirst("^0+(?!$)", ""));
        } else {
            String magnitudeOnes = "";
            for (int i = 0; i < sum.length(); i++)
                magnitudeOnes += (sum.charAt(i) == '0') ? '1' : '0';
            String magnitude = add(magnitudeOnes, "0".repeat(width - 1) + "1");
            System.out.println("Difference: -" + magnitude.replaceFirst("^0+(?!$)", ""));
        }
        sc.close();
    }
}
