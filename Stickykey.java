
import java.util.Scanner;

public class Stickykey {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            String s = sc.next();

            int ans = 0;

            for (int i = 0; i < s.length() - 1; i++) {

                if (s.charAt(i) == s.charAt(i + 1)) {

                    ans++;

                    while (i < s.length() - 1 &&
                           s.charAt(i) == s.charAt(i + 1)) {

                        i++;
                    }
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
