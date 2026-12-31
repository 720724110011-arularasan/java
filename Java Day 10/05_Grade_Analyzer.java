import java.util.Scanner;
public class Grade_Analyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter grade (A/B/C/D/F): ");
        char g = Character.toUpperCase(sc.next().charAt(0));
        switch (g) {
            case 'A': System.out.println("Excellent - Outstanding performance"); break;
            case 'B': System.out.println("Good - Keep it up"); break;
            case 'C': case 'D': System.out.println("Average - Need improvement"); break;
            case 'F': System.out.println("Fail - Work harder"); break;
            default: System.out.println("Invalid grade");
        }
    }
}
