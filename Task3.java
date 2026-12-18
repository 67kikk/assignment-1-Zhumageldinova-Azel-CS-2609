import java.util.Scanner;
import java.util.NoSuchElementException;

// Task 3: a^n mod m, two ways
public class Task3 {
    static long callsSlow = 0;
    static long callsFast = 0;

    // a^n = a * a^(n-1)
    static long powSlow(long a, long n, long m) {
        callsSlow++;
        if (n == 0) {
            return 1 % m;
        }
        return (a % m) * powSlow(a, n - 1, m) % m;
    }

    // a^n = (a^(n/2))^2, and one more * a if n is odd
    static long powFast(long a, long n, long m) {
        callsFast++;
        if (n == 0) {
            return 1 % m;
        }
        long half = powFast(a, n / 2, m);
        long result = half * half % m;
        if (n % 2 == 1) {
            result = result * (a % m) % m;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            long a = sc.nextLong();
            long n = sc.nextLong();
            long m = sc.nextLong();
            if (n < 0) {
                System.out.println("Error: n must be >= 0");
                return;
            }
            if (m <= 0 || m > 3000000000L) {
                System.out.println("Error: m must be from 1 to 3000000000");
                return;
            }

            try {
                System.out.println("slow: " + powSlow(a, n, m) + " (calls: " + callsSlow + ")");
            } catch (StackOverflowError e) {
                System.out.println("slow: StackOverflowError, too many nested calls");
            }

            System.out.println("fast: " + powFast(a, n, m) + " (calls: " + callsFast + ")");
        } catch (NoSuchElementException e) {
            System.out.println("Error: wrong input");
        }
    }
}
