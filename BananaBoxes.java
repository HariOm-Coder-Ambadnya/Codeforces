
import java.util.*;

public class BananaBoxes {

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

        int[] pos = new int[n + 1];

        for (int i = 0; i < n; i++) {

            int a = sc.nextInt();

            pos[a] = i + 1;
        }

        long ans = 0;
        int curr = 1;

        for (int i = n; i >= 1; i--) {

            ans += Math.abs(curr - pos[i]);

            curr = pos[i];
        }

        System.out.println(ans);
    }
}
