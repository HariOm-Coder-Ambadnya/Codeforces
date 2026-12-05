import java.util.Arrays;
import java.util.Scanner;

public class gravityflip {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int k = sc.nextInt();
        int[] arr = new int[k];

        for(int i = 0 ; i < k ; i++){
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        for (int i : arr) {
            System.out.print( i + " ");
        }
        
    }
}
