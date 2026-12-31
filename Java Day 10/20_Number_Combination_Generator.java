public class Number_Combination_Generator {
    public static void main(String[] args) {
        int count = 0;
        for (int a = 1; a <= 5; a++)
            for (int b = 1; b <= 5; b++) {
                if (b == a) continue;
                for (int c = 1; c <= 5; c++) {
                    if (c == a || c == b) continue;
                    if ((a+b+c) % 2 == 0) continue;
                    System.out.println("" + a + b + c);
                    count++;
                    if (count == 10) break;
                }
                if (count == 10) break;
            }
    }
}
