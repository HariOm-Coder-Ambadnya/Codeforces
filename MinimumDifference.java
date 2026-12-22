
import java.util.Scanner;

public class MinimumDifference {

    static boolean isPossible(long n, long s, long d) {

        long minSum = n * (n + 1) / 2;

        // Smallest possible range of n distinct integers
        long minDiff = n - 1;

        // Find the minimum starting value a
        long a = 1;

        // Minimum sum for a given starting value
        // Maximum sum within difference d
        long min = n * a + n * (n - 1) / 2;
        long max = n * (a + d) - n * (n - 1) / 2;

        return min <= s && s <= max;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            long n = sc.nextLong();
            long s = sc.nextLong();

            if (s < n * (n + 1) / 2) {
                System.out.println(-1);
                continue;
            }

            long low = n - 1;
            long high = s - 1;

            while (low < high) {

                long mid = low + (high - low) / 2;

                if (isPossible(n, s, mid)) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }

            long d = low;

            // Construct the answer
            long start = (s - n * (n - 1) / 2) / n;

            long[] arr = new long[(int) n];

            for (int i = 0; i < n; i++) {
                arr[i] = start + i;
            }

            // Distribute remaining sum
            long currentSum = 0;

            for (int i = 0; i < n; i++) {
                currentSum += arr[i];
            }

            long remaining = s - currentSum;

            for (int i = (int)n - 1; i >= 0 && remaining > 0; i--) {

                long maxValue = start + d - (n - 1 - i);
                long add = Math.min(remaining, maxValue - arr[i]);

                arr[i] += add;
                remaining -= add;
            }

            for (long num : arr) {
                System.out.print(num + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
