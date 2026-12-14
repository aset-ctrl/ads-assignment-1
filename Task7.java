import java.util.Scanner;

public class Task7 {
    static long calls = 0;

    public static void generateSubsets(int current, int n, int k, String subset) {
        calls++;
        if (k == 0) {
            System.out.print("{" + subset + "} ");
            return;
        }
        if (current > n || (n - current + 1) < k) {
            return;
        }
        String nextSubset = subset.isEmpty() ? String.valueOf(current) : subset + "," + current;
        generateSubsets(current + 1, n, k - 1, nextSubset);
        generateSubsets(current + 1, n, k, subset);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input");
            return;
        }
        int n = scanner.nextInt();
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input");
            return;
        }
        int k = scanner.nextInt();

        if (n < 0 || k < 0 || k > n) {
            System.out.println("Invalid input: must satisfy 0 <= k <= n");
            return;
        }

        calls = 0;
        generateSubsets(1, n, k, "");
        System.out.println();
        System.out.println("calls: " + calls);
    }
}
