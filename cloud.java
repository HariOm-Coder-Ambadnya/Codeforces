
import java.util.*;

public class cloud {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            String s = sc.next();

            boolean found = false;

            for (int i = 0; i < n - 1; i++) {

                if (s.charAt(i) == s.charAt(i + 1)) {
                    found = true;
                    break;
                }
            }

            if (n % 2 == 0 && found) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }

        sc.close();
    }
}
