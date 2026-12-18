import java.util.Scanner;
import java.util.NoSuchElementException;

// Task 2: maximum of an array
public class Task2 {
    static long calls = 0;

    // maximum of the elements a[i], a[i+1], ..., a[last]
    static int maxOfArray(int[] a, int i) {
        calls++;
        if (i == a.length - 1) {            // base case: only one element left
            return a[i];
        }
        int maxOfRest = maxOfArray(a, i + 1);
        if (a[i] > maxOfRest) {
            return a[i];
        }
        return maxOfRest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Error: the array is empty, there is no maximum");
                return;
            }
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            System.out.println(maxOfArray(a, 0));
            System.out.println("calls: " + calls);
        } catch (NoSuchElementException e) {
            System.out.println("Error: wrong input");
        }
    }
}
