public class kadans_algo {
    public static void kadans(int arr[]){
        int cs=0;
        int ms=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            cs+=arr[i];
            if(cs<0){
                cs=0;
            }
            ms=Math.max(cs, ms);
        }
        System.out.println(ms);
    }
    public static void main(String[] args) {
        int arr[]={2,-3,4,1,3,6};
        kadans(arr);
        
    }
    
}
