
import java.util.Scanner;

public class Divisibilityxor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int k = sc.nextInt();

            if (k > n + 1) {
                System.out.println("NO");
                continue;
            }

            System.out.println("YES");

            long target = 1L << n;

            if (k == 1) {
                System.out.println(1);
                System.out.println(target);
                continue;
            }

            if (k == 2) {
                System.out.println(2);
                System.out.println(1 + " " + (target + 1));
                continue;
            }


            int r = k - 1;

        
            if (r % 2 != n % 2) {
                r++;
            }

            int m = r + 1;

            long[] a = new long[m];

            a[0] = 1;
            a[1] = 3;

           
            for (int i = 2; i < r; i++) {
                a[i] = a[i - 1] * 2;
            }

            a[r] = target ^ (1L << (r - 1));

            System.out.println(m);

            for (int i = 0; i < m; i++) {
                System.out.print(a[i] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
