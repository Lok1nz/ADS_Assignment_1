import java.util.Scanner;

public class Main {

    public static int sumOfSquares(int n) {
        // Time: O(n)
        // We call the function n times

        if (n <= 1) {
            return n;
        }

        return n * n + sumOfSquares(n - 1);
    }

    public static int sumArray(int[] arr, int n) {
        // Time: O(n)
        // We go through all elements one by one

        if (n == 0) {
            return 0;
        }

        return arr[n - 1] + sumArray(arr, n - 1);
    }

    public static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b - 0, n - 1); // simple recursion
    }

    public static int sumPowers(int b, int n) {
        // Time: O(n^2)
        // For every step we also calculate power

        if (n == 0) {
            return 1;
        }

        return power(b, n) + sumPowers(b, n - 1);
    }

    public static void reversePrint(int n, Scanner sc) {
        // Time: O(n)
        // We read and print each number once

        if (n == 0) {
            return;
        }

        int x = sc.nextInt();

        reversePrint(n - 1, sc);

        System.out.print(x + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Task 1
        int n1 = 4;
        System.out.println(sumOfSquares(n1));

        // Task 2
        int[] arr = {5, 2, 7, 1};
        System.out.println(sumArray(arr, arr.length));

        // Task 3
        int b = 2;
        int n3 = 3;
        System.out.println(sumPowers(b, n3));

        // Task 4
        int n4 = sc.nextInt();
        reversePrint(n4, sc);
    }
}