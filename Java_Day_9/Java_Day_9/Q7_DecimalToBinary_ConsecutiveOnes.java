import java.util.Scanner;

class Q7_DecimalToBinary_ConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter a non-negative number.");
        } else {
            int temp = n, current = 0, max = 0;
            String binary = "";
            if (temp == 0) binary = "0";

            while (temp > 0) {
                int bit = temp % 2;
                binary = bit + binary;
                if (bit == 1) {
                    current++;
                    if (current > max) max = current;
                } else {
                    current = 0;
                }
                temp /= 2;
            }

            System.out.println("Binary: " + binary);
            System.out.println("Maximum consecutive 1s: " + max);
        }
        sc.close();
    }
}
