import java.util.Scanner;
public class Menu_Number_Converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();
        System.out.println("1.Binary  2.Octal  3.Hexadecimal");
        System.out.print("Choice: ");
        int ch = sc.nextInt();
        String result = "";
        int base = (ch == 1) ? 2 : (ch == 2) ? 8 : (ch == 3) ? 16 : 0;
        if (base == 0) { System.out.println("Invalid choice"); return; }
        if (n == 0) result = "0";
        char[] digits = "0123456789ABCDEF".toCharArray();
        while (n > 0) {
            result = digits[n % base] + result;
            n /= base;
        }
        System.out.println("Result: " + result);
    }
}
