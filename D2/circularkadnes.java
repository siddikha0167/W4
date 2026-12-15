public class circularkadnes {
    public static void main(String[] args) {
        int[] arr={5,-3,5};
        int n=arr.length;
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
        System.out.println("Total Sum: "+totalsum);
        System.out.println("Maximum Sum: "+maxsum);
        System.out.println("Minimum Sum: "+minsum);
        if(maxsum<0){
            System.out.println(maxsum);
        }else{
            int sum=totalsum-minsum;
            System.out.println(Math.max(maxsum,sum));
        }
    }
}
