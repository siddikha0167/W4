

import java.util.Scanner;

public class T8B8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;
        int max = 0;

        for(int i = 0; i < n; i++) {
            if(arr[i] > 0) {
                count++;
                max = Math.max(max, count);
            }
            else {
                count = 0;
            }
        }

        System.out.println("Longest positive subarray length: " + max);
    }
}
