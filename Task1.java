import java.util.Scanner;
import java.util.NoSuchElementException;

// Task 1: sum of digits of n in base b
public class Task1 {
    static long calls = 0;

    static long digitSum(long n, long b) {
        calls++;
        if (n == 0) return 0;                  // base case
        return n % b + digitSum(n / b, b);     // last digit + the rest
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            long n = sc.nextLong();
            long b = sc.nextLong();
            if (b < 2) {
                System.out.println("Error: base must be at least 2");
                return;
            }
            if (n < 0) {
                System.out.println("Note: n is negative, using |n|");
                n = -n;
            }
            System.out.println(digitSum(n, b));
            System.out.println("calls: " + calls);
        } catch (NoSuchElementException e) {
            System.out.println("Error: wrong input");
        }
    }
}
