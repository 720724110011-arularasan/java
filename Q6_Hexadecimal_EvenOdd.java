import java.util.Scanner;

class Q6_Hexadecimal_EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.next().toUpperCase();

        char last = hex.charAt(hex.length() - 1);
        if (!hex.matches("[0-9A-F]+")) {
            System.out.println("Invalid hexadecimal number.");
        } else {
            int value = (last >= '0' && last <= '9') ? last - '0' : last - 'A' + 10;
            System.out.println(value % 2 == 0 ? "Even" : "Odd");
        }
        sc.close();
    }
}
