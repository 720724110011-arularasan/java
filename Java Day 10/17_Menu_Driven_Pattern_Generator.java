import java.util.Scanner;
public class Menu_Driven_Pattern_Generator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1.Triangle 2.Inverted 3.Hollow Square 4.Number Pyramid 5.Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            if (ch == 5) break;
            System.out.print("Rows/size: ");
            int n = sc.nextInt();
            switch (ch) {
                case 1:
                    for (int i=1;i<=n;i++){ for(int j=1;j<=i;j++) System.out.print("* "); System.out.println(); }
                    break;
                case 2:
                    for (int i=n;i>=1;i--){ for(int j=1;j<=i;j++) System.out.print("* "); System.out.println(); }
                    break;
                case 3:
                    for (int i=1;i<=n;i++){ for(int j=1;j<=n;j++) System.out.print(i==1||i==n||j==1||j==n?"* ":"  "); System.out.println(); }
                    break;
                case 4:
                    for(int i=1;i<=n;i++){ for(int s=1;s<=n-i;s++) System.out.print(" "); for(int j=1;j<=i;j++) System.out.print(j); for(int j=i-1;j>=1;j--) System.out.print(j); System.out.println(); }
                    break;
                default: System.out.println("Invalid choice");
            }
        }
    }
}
