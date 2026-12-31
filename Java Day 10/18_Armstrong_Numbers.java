public class Armstrong_Numbers {
    public static void main(String[] args) {
        int found = 0;
        for (int n = 1; n <= 10000; n++) {
            int x = n, digits = 0, sum = 0;
            while (x > 0) { digits++; x /= 10; }
            x = n;
            while (x > 0) {
                int d = x % 10, power = 1;
                for (int k = 1; k <= digits; k++) power *= d;
                sum += power;
                x /= 10;
            }
            if (sum != n) continue;
            System.out.print(n + " ");
            found++;
            if (found == 5) break;
        }
    }
}
