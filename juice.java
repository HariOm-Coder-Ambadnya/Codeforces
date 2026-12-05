import java.util.*;

public class juice {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int k = sc.nextInt();
            long x = sc.nextLong();

            long[] a = new long[n];

            long total = 0;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
                total += a[i];
            }

            Arrays.sort(a);

            long juiceSum = 0;

            for (int i = 0; i + k <= n; i += k) {

                long groupSum = 0;

                for (int j = i; j < i + k; j++) {
                    groupSum += a[j];
                }

                if (groupSum < x) {
                    total = total - groupSum + x;
                } else {
                    break;
                }
            }

            System.out.println(total);
        }

        sc.close();
    }
}
