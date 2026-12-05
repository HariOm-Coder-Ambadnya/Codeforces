import java.util.Arrays;
import java.util.Scanner;

public class compositeprime{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while(t-- > 0){

            int n = sc.nextInt();

            if(n < 4){
                System.out.println(-1);
            }else{

                int[] arr = new int[n];

                for (int i = 0; i < n; i++) {
                    arr[i] = i + 1;
                }

                int temp = arr[0];
                arr[0] = arr[3];
                arr[3] = temp;

                 for (int i = 0; i < n; i++) {
                    System.out.print(arr[i] + " ");
                }

                System.out.println();

            }
        }

    }
}