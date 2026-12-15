import java.util.Scanner;

public class T9C4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size : ");
        int n=sc.nextInt();
        System.out.println("Enter array elements : ");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
         int currentSum=arr[0];
        int max=arr[0];
        int tempstart=0,start=0,end=0;
        for(int i=1;i<arr.length;i++){
           if(arr[i]>currentSum+arr[i]){
            currentSum=arr[i];
            tempstart=i;
           }else{
            currentSum=currentSum+arr[i];
           }
           if(currentSum>max){
            max=currentSum;
            start=tempstart;
            end=i;
           }
        }
        System.out.println("Maximum sum : "+max);
        System.out.print("Subarray : ");
        for(int i=start;i<=end;i++){
            System.out.print(arr[i]+" ");
           
        }
    }
}
