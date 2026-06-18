public class prefix_sum {
    public static void prefix(int arr[], int n){
        int currsum=0;
        int maxsum=Integer.MIN_VALUE;
        int prefix_sum[]=new int [n];
        prefix_sum[0]=arr[0];
        for(int i=1;i<prefix_sum.length;i++){
            prefix_sum[i]=prefix_sum[i-1]+arr[i];
        }
        //start..
        for(int i=0;i<n;i++){
            int start=i;
        //end
        for(int j=i;j<n;j++){
            int end=j;
            currsum=start==0?prefix_sum[end]:prefix_sum[end]-prefix_sum[start-1];
        }
        if(currsum>maxsum){
            maxsum=currsum;
        }
    }
    System.out.println("Max sum is:"+maxsum); 
    }
    public static void main(String[] args) {
        int arr[]={1,-2,6,-1,3};
        int n=arr.length;
        prefix(arr, n);
        
    }
}
