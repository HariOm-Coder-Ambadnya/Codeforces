import java.util.Scanner;

public class Tiredknight {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int max = Integer.MIN_VALUE;

            for (int i = 0; i < n; i++) {

                int strength = sc.nextInt();

                if (i == 0 || i == n - 1) {
                    max = Math.max(max, strength - 1);
                } else {
                    max = Math.max(max, strength - 2);
                }
            }

            System.out.println(max);
        }
    }
}