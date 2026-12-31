import java.util.Scanner;
public class Floyd_Triangle_Alternate_Rows {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Rows: ");
        int n = sc.nextInt(), value = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (i % 2 == 1) System.out.print(value + " ");
                else System.out.print(value + " ");
                value++;
            }
            System.out.println();
        }
        System.out.println("Odd numbers in alternate rows:");
        int odd = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (i % 2 == 1) { System.out.print(odd + " "); odd += 2; }
            }
            System.out.println();
        }
    }
}
