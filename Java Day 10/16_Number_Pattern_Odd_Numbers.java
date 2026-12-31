import java.util.Scanner;
public class Number_Pattern_Odd_Numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (j % 2 == 0) continue;
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
