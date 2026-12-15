public class T8B7 {
    public static void main(String[] args) {
        int[] arr={-2,1,-3,4,-1,2,1,-5,4};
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
        System.out.println("Start index : "+start);
        System.out.println("Ending index : "+end);
        System.out.print("Subarray : ");
        for(int i=start;i<=end;i++){
            System.out.print(arr[i]+" ");
           
        }
        
    }
}
