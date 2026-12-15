

import java.util.Scanner;

public class  T9C7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int noDelete = arr[0];
        int oneDelete = 0;
        int max = arr[0];

        for (int i = 1; i < n; i++) {
            oneDelete = Math.max(noDelete, oneDelete + arr[i]);
            noDelete = Math.max(arr[i], noDelete + arr[i]);

            max = Math.max(max, Math.max(noDelete, oneDelete));
        }

        System.out.println(max);
    }
}
