import java.util.Scanner;

public class T2A2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size : ");
        int n=sc.nextInt();
        System.out.println("Enter array elements : ");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int count=n*(n+1)/2;
        System.out.println("Total no of subarray : "+count);
    }
}
