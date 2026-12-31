import java.util.Scanner;
public class Student_Marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0, count = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter mark for student " + i + " (-1 to stop): ");
            int mark = sc.nextInt();
            if (mark == -1) break;
            if (mark < 0 || mark > 100) continue;
            sum += mark;
            count++;
        }
        if (count > 0) System.out.println("Average: " + (sum / (double) count));
        else System.out.println("No valid marks");
    }
}
