import java.util.Scanner;
import java.util.NoSuchElementException;

// Task 7, variant 1: all binary strings of length n
public class Task7_v1 {
    static long calls = 0;

    static void generate(int n, String current) {
        calls++;
        if (current.length() == n) {
            System.out.print(current + " ");
            return;
        }
        generate(n, current + "0");
        generate(n, current + "1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int n = sc.nextInt();
            if (n < 0) {
                System.out.println("Error: n must be >= 0");
                return;
            }
            generate(n, "");
            System.out.println();
            System.out.println("calls: " + calls);
        } catch (NoSuchElementException e) {
            System.out.println("Error: wrong input");
        }
    }
}
