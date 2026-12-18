import java.util.Scanner;
import java.util.NoSuchElementException;

// Task 6: Tower of Hanoi
public class Task6 {
    static long calls = 0;
    static long moves = 0;
    static long[] movesOfDisk = new long[64];

    static void hanoi(int n, char from, char helper, char to, boolean print) {
        calls++;
        if (n == 0) return;                          // base case: nothing to move
        hanoi(n - 1, from, to, helper, print);       // n-1 disks to the helper peg
        moves++;
        movesOfDisk[n]++;
        if (print) System.out.println("disk " + n + ": " + from + " -> " + to);
        hanoi(n - 1, helper, from, to, print);       // n-1 disks on top of disk n
    }

    static void reset() {
        calls = 0;
        moves = 0;
        movesOfDisk = new long[64];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int n = sc.nextInt();
            if (n < 0 || n > 25) {
                System.out.println("Error: n must be from 0 to 25");
                return;
            }
            hanoi(n, 'A', 'B', 'C', true);
            System.out.println(moves);
            System.out.println("calls: " + calls);

            System.out.println("--- moves for n = 1..6 ---");
            for (int k = 1; k <= 6; k++) {
                reset();
                hanoi(k, 'A', 'B', 'C', false);
                System.out.println("n = " + k + ": " + moves + " moves");
            }
            reset();
            hanoi(10, 'A', 'B', 'C', false);
            System.out.println("n = 10, disk 3 moves " + movesOfDisk[3] + " times");
        } catch (NoSuchElementException e) {
            System.out.println("Error: wrong input");
        }
    }
}
