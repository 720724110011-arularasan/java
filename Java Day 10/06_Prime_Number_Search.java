import java.util.Scanner;
public class Prime_Number_Search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter lower and upper limits: ");
        int low = sc.nextInt(), high = sc.nextInt();
        for (int n = low; n <= high; n++) {
            if (n < 2) continue;
            boolean prime = true;
            for (int d = 2; d <= n / d; d++) {
                if (n % d == 0) { prime = false; break; }
            }
            if (!prime) continue;
            System.out.print(n + " ");
            if (n == high) break;
        }
    }
}
