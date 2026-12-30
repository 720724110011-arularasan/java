import java.util.Scanner;

class Q8_TwosComplement_Verification {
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.next();

        if (!binary.matches("[01]+")) {
            System.out.println("Invalid binary number.");
        } else {
            String ones = "";
            for (int i = 0; i < binary.length(); i++)
                ones += (binary.charAt(i) == '0') ? '1' : '0';

            String one = "0".repeat(binary.length() - 1) + "1";
            String twos = add(ones, one);

            System.out.println("2's complement: " + twos);
            String check = add(binary, twos);
            System.out.println("Addition result (carry discarded): " + check);
            System.out.println(check.equals("0".repeat(binary.length()))
                    ? "Verified successfully." : "Verification failed.");
        }
        sc.close();
    }
}
