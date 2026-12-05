import java.util.*;

public class Picnicfortwo {

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            long n = sc.nextLong();
            long a = sc.nextLong();
            long b = sc.nextLong();

            long d1 = gcd(n, a);
            long d2 = gcd(n, b);

            long commonDivisor = gcd(d1, d2);

            long lcm = (d1 / commonDivisor) * d2;

            long ans = n / lcm;

            System.out.println(ans);
        }

        sc.close();
    }
}
