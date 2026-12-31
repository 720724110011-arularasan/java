public class First_Number_Divisible_by_7_and_11 {
    public static void main(String[] args) {
        for (int n = 100; n <= 999; n++) {
            if (n % 7 != 0 || n % 11 != 0) continue;
            System.out.println("First number: " + n);
            break;
        }
    }
}
