public class maxsub {
   public static void main(String[] args) {
        int[] arr={1,2,3};
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                max=Math.max(max, sum);
            }
           
        }
        System.out.println(max);
    } 
}
