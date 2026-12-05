import java.util.Scanner;

public class DiversityString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();

            int ones = 0;
            int zero = 0;

            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == '1') {
                    ones++;
                } else {
                    zero++;
                }

            }

            int mincount = Math.max(0, Math.min(ones, zero) - k);

            int maxcount = n - mincount;

            long ans = 1L
                    + (long) maxcount * (maxcount + 1) / 2
                    + (long) mincount * (mincount + 1) / 2;

            System.out.println(ans);

        }

    }
}
