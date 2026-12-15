import java.util.Scanner;

public class T9C2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size : ");
        int n=sc.nextInt();
        System.out.println("Enter array elements : ");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int currentmax=arr[0];
        int max=arr[0];
        for(int i=1;i<n;i++){
            currentmax=Math.max(arr[i],currentmax+arr[i]);
            max=Math.max(max,currentmax);
        }
        System.out.println(max);
    }
}
