import java.util.Scanner;

public class Task3 {
    static int callsNaive = 0;
    static int callsFast = 0;

    public static long powerNaive(long a, long n, long m) {
        callsNaive++;
        if (m == 1) {
            return 0;
        }
        if (n == 0) {
            return 1 % m;
        }
        return ((a % m) * powerNaive(a, n - 1, m)) % m;
    }

    public static long powerFast(long a, long n, long m) {
        callsFast++;
        if (m == 1) {
            return 0;
        }
        if (n == 0) {
            return 1 % m;
        }
        long half = powerFast(a, n / 2, m);
        long res = (half * half) % m;
        if (n % 2 == 1) {
            res = (res * (a % m)) % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long a = scanner.nextLong();
        long n = scanner.nextLong();
        long m = scanner.nextLong();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid input: n must be >= 0 and m > 0");
            return;
        }

        callsNaive = 0;
        long res1 = powerNaive(a, n, m);
        System.out.println("Naive: " + res1 + " (calls: " + callsNaive + ")");

        callsFast = 0;
        long res2 = powerFast(a, n, m);
        System.out.println("Fast: " + res2 + " (calls: " + callsFast + ")");
    }
}
