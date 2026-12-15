import java.util.Scanner;

public class T8B6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size : ");
        int n=sc.nextInt();
        System.out.println("Enter array elements : ");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter max sum array size : ");
        int k=sc.nextInt();
        if(k <= 0 || k > n) {
            System.out.println("Invalid K");
            return;
        }
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        int min=sum;
        
        for(int i=k;i<n;i++){
            sum=sum-arr[i-k]+arr[i];
            min=Math.min(min, sum);
        }
        System.out.println("Min sum of subarray of size "+k+" : "+min);
    }
}
