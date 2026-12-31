import java.util.Scanner;
public class Number_Property_Analyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        System.out.println("1.Positive/Negative 2.Even/Odd 3.Divisible by 5 4.Palindrome");
        System.out.print("Choice: ");
        int ch = sc.nextInt();
        switch (ch) {
            case 1: System.out.println(n >= 0 ? "Positive" : "Negative"); break;
            case 2: System.out.println(n % 2 == 0 ? "Even" : "Odd"); break;
            case 3: System.out.println(n % 5 == 0 ? "Divisible by 5" : "Not divisible by 5"); break;
            case 4:
                int x = n, rev = 0;
                while (x > 0) { rev = rev * 10 + x % 10; x /= 10; }
                System.out.println(n == rev ? "Palindrome" : "Not palindrome"); break;
            default: System.out.println("Invalid choice");
        }
    }
}
