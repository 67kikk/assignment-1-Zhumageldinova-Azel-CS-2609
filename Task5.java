import java.util.Scanner;
import java.util.NoSuchElementException;

// Task 5: mystery (only to check your hand-made answer)
public class Task5 {
    static long calls = 0;

    static void mystery(int n) {
        calls++;
        if (n <= 0) return;
        System.out.print(n + " ");
        mystery(n - 2);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int n = sc.nextInt();
            mystery(n);
            System.out.println();
            System.out.println("calls: " + calls);
        } catch (NoSuchElementException e) {
            System.out.println("Error: wrong input");
        }
    }
}
