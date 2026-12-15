import java.util.Scanner;

public class T9C6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int currentmax = arr[0];
        int currentmin = arr[0];
        int max = arr[0];

        for (int i = 1; i < n; i++) {
            int temp = currentmax;

            currentmax = Math.max(arr[i], Math.max(currentmax * arr[i], currentmin * arr[i]));

            currentmin = Math.min(arr[i], Math.min(temp * arr[i], currentmin * arr[i]));

            max = Math.max(max, currentmax);
        }

        System.out.println(max);
    }
}