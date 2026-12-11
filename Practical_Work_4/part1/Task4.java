package part1;

import java.util.Arrays;
import java.util.Scanner;

public class Task4 {
    // Сколько вариантов заполнения оставшихся цифр дают нужную сумму.
    public static long count(int digits, int sum, long[][] cache) {
        if (sum < 0 || sum > digits * 9) {
            return 0;
        }
        if (digits == 0) {
            return sum == 0 ? 1 : 0;
        }
        if (cache[digits][sum] != -1) {
            return cache[digits][sum];
        }
        long total = 0;
        for (int digit = 0; digit <= 9; digit++) {
            total += count(digits - 1, sum - digit, cache);
        }
        cache[digits][sum] = total;
        return total;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int k = scanner.nextInt();
        int s = scanner.nextInt();
        if (k < 1 || k > 18 || s < 0 || s > 9 * k) {
            System.out.println("Некорректные данные");
            return;
        }

        long[][] cache = new long[k + 1][s + 1];
        for (long[] row : cache) {
            Arrays.fill(row, -1);
        }

        long answer = 0;
        // Первая цифра не может быть нулём.
        for (int first = 1; first <= 9; first++) {
            answer += count(k - 1, s - first, cache);
        }
        System.out.println(answer);
    }
}
