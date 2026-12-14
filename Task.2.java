import java.util.Scanner;

public class Task2 {
    static int calls = 0;

    public static int findMax(int[] arr, int n) {
        calls++;
        if (n == 1) {
            return arr[0];
        }
        return Math.max(arr[n - 1], findMax(arr, n - 1));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input");
            return;
        }
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Array is empty");
            return;
        }

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        calls = 0;
        int maxVal = findMax(arr, n);
        System.out.println(maxVal + " (calls: " + calls + ")");
    }
}
