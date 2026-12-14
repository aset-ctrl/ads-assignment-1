import java.util.Scanner;

public class Task1 {
    static int calls = 0;

    public static int sumDigits(int n, int b) {
        calls++;
        if (n < 0) {
            return sumDigits(-n, b);
        }
        if (n == 0) {
            return 0;
        }
        return (n % b) + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int b = scanner.nextInt();

        if (b < 2) {
            System.out.println("Base must be >= 2");
            return;
        }

        calls = 0;
        int result = sumDigits(n, b);
        System.out.println(result + " (calls: " + calls + ")");
    }
}
