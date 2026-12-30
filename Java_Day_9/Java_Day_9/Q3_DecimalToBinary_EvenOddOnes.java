import java.util.Scanner;

class Q3_DecimalToBinary_EvenOddOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter a non-negative number.");
        } else {
            int temp = n, count = 0;
            String binary = "";
            if (temp == 0) binary = "0";

            while (temp > 0) {
                int bit = temp % 2;
                binary = bit + binary;
                if (bit == 1) count++;
                temp /= 2;
            }

            System.out.println("Binary: " + binary);
            System.out.println("Number of 1s: " + count);
            System.out.println(count % 2 == 0 ? "Even number of 1s" : "Odd number of 1s");
        }
        sc.close();
    }
}
