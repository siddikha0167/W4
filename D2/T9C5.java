import java.util.Scanner;

public class T9C5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size : ");
        int n=sc.nextInt();
        System.out.println("Enter array elements : ");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
        int totalsum=arr[0];
        int currentmax=arr[0];
        int maxsum=arr[0];
        int currentMin=arr[0];
        int minsum=arr[0];
        for(int i=1;i<n;i++){
            totalsum+=arr[i];

            currentmax=Math.max(arr[i], currentmax+arr[i]);
            maxsum=Math.max(maxsum, currentmax);

            currentMin=Math.min(arr[i],currentMin+arr[i]);
            minsum=Math.min(minsum,currentMin);
        }
        if(maxsum<0){
            System.out.println(maxsum);
        }else{
            int sum=totalsum-minsum;
            System.out.println(Math.max(maxsum,sum));
        }
    }
}
