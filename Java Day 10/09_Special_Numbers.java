public class Special_Numbers {
    public static void main(String[] args) {
        int found = 0;
        for (int n = 1; n <= 1000; n++) {
            int x = n, sum = 0;
            while (x > 0) { sum += x % 10; x /= 10; }
            if (sum % 5 != 0) continue;
            System.out.print(n + " ");
            found++;
            if (found == 5) break;
        }
    }
}
