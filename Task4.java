import java.util.Scanner;

public class Task4 {
    static long calls = 0;

    public static long G(int n, long p, long q) {
        calls++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return G(n - 1, p, q) + G(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long p = scanner.nextLong();
        long q = scanner.nextLong();
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Invalid input: n must be >= 0");
            return;
        }

        calls = 0;
        long result = G(n, p, q);
        System.out.println(result + " (calls: " + calls + ")");
    }
}
