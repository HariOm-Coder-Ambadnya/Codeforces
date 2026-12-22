
import java.util.Scanner;

public class TanayaAndDairy {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            String s = sc.next();

            long x = 1;

            for (int i = s.length() - 1; i >= 0; i--) {

                if (s.charAt(i) == 'S') {
                    x = 2 * x + 1;
                }
                else {

                    if (x == 1) {
                        x = -1;
                        break;
                    }

                    x = x + 1;
                }
            }

            System.out.println(x);
        }

        sc.close();
    }
}
