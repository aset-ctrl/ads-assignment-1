import java.util.Scanner;

public class Task6 {
    static long calls = 0;
    static long moves = 0;

    public static void hanoi(int n, char from, char to, char aux) {
        calls++;
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, aux, to);
        moves++;
        System.out.println("disk " + n + ": " + from + " -> " + to);
        hanoi(n - 1, aux, to, from);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input");
            return;
        }
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Invalid input: n must be >= 0");
            return;
        }

        calls = 0;
        moves = 0;
        hanoi(n, 'A', 'C', 'B');
        System.out.println(moves);
        System.out.println("calls: " + calls);
    }
}
