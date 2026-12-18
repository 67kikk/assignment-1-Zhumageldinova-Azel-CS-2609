import java.util.Scanner;
import java.util.NoSuchElementException;

// Task 4: G(0) = p, G(1) = q, G(n) = G(n-1) + G(n-2)
public class Task4 {
    static long calls = 0;

    static long g(int n, long p, long q) {
        calls++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return g(n - 1, p, q) + g(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            long p = sc.nextLong();
            long q = sc.nextLong();
            int n = sc.nextInt();
            if (n < 0) {
                System.out.println("Error: n must be >= 0");
                return;
            }
            System.out.println(g(n, p, q) + " (calls: " + calls + ")");
        } catch (NoSuchElementException e) {
            System.out.println("Error: wrong input");
        }
    }
}
