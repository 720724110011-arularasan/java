import java.util.Scanner;
public class Password_Validation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correct = "java123";
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter password: ");
            String p = sc.nextLine();
            if (p.equals(correct)) {
                System.out.println("Login successful");
                break;
            }
            System.out.println("Wrong password");
            if (i == 3) System.out.println("Three attempts completed");
        }
    }
}
