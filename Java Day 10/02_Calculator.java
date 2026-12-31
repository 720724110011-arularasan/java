import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        int a = sc.nextInt(), b = sc.nextInt();
        System.out.print("Enter operator (+,-,*,/,%): ");
        char op = sc.next().charAt(0);
        switch (op) {
            case '+': System.out.println(a + b); break;
            case '-': System.out.println(a - b); break;
            case '*': System.out.println(a * b); break;
            case '/':
                if (b == 0) System.out.println("Division by zero");
                else System.out.println(a / b);
                break;
            case '%':
                if (b == 0) System.out.println("Division by zero");
                else System.out.println(a % b);
                break;
            default: System.out.println("Invalid operator");
        }
    }
}
