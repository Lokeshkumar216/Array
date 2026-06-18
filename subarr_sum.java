public class subarr_sum {
    public static void subarraysum(int arr[]){
        int current_sum=0;
        int max_sum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int start=i;
            // for end.
            for(int j=i;j<arr.length-1;j++){
                int end=j;
                //for print.
                current_sum=0;
                for(int k=start;k<=end;k++){
                    current_sum+=arr[k];
                }
                System.out.println(current_sum);
                    if(current_sum>max_sum){
                        max_sum=current_sum;
                    }
                }
            }
            System.out.println("maximum sum is:"+max_sum);
        }
        
    public static void main(String[] args) {
        int arr[]={2,3,4,5,6};
        subarraysum(arr);
        
    }
    
}
