
import java.util.Scanner;

public class Tediousproblem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            solve(sc);
        }

        sc.close();
    }

    public static void solve(Scanner sc) {

        int n = sc.nextInt();
        long x = sc.nextLong();

        long[] arr = new long[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }

        long prev = 0;

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {

            long a = arr[i];

            long add = a + x;
            long mul = a * x;

            long best = Long.MAX_VALUE;
            char operation = '?';

            if (a >= prev && a < best) {
                best = a;
                operation = '-';
            }

            if (add >= prev && add < best) {
                best = add;
                operation = '+';
            }

            if (mul >= prev && mul < best) {
                best = mul;
                operation = '*';
            }

            if (operation == '?') {
                System.out.println(-1);
                return;
            }

            ans.append(operation);
            prev = best;
        }

        System.out.println(ans);
    }
}
