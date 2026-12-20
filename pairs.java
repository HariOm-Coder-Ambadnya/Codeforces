
import java.util.*;

public class pairs {

    public static int lowerBound(ArrayList<Integer> list, int target) {

        int low = 0;
        int high = list.size();

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (list.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            HashMap<Integer, Integer> last = new HashMap<>();

            HashMap<Integer, ArrayList<Integer>> positions = new HashMap<>();

            int left = 0;
            long ans = 0;

            for (int j = 0; j < n; j++) {

                int value = a[j];

                // Count previous occurrences that form suitable pairs
                ArrayList<Integer> list = positions.get(value);

                if (list != null) {

                    int index = lowerBound(list, left - 1);

                    ans += list.size() - index;
                }

                // Update the left boundary of the distinct suffix
                if (last.containsKey(value)) {
                    left = Math.max(left, last.get(value) + 1);
                }

                last.put(value, j);

                // Store the current position
                positions.putIfAbsent(value, new ArrayList<>());

                positions.get(value).add(j);
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
