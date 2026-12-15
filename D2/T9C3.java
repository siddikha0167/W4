import java.util.Scanner;

public class T9C3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size : ");
        int n=sc.nextInt();
        System.out.println("Enter array elements : ");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            int a=sc.nextInt();
            if(a<0){
                arr[i]=a;
            }else{
                System.out.println("Enter valid number");
                i--;
            }
        }
        int currentSum=arr[0];
        int max=arr[0];
        for(int i=1;i<n;i++){
            currentSum=Math.max(arr[i],currentSum+arr[i]);
            max=Math.max(max,currentSum);
        }
        System.out.println("Max : "+max);
    }
}
