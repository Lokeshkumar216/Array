public class subarrs_of_arr {
    public static void subarrays(int arr[]){
        //for start.
        for(int i=0;i<=arr.length-1;i++){
            int start=i;
            // for end.
            for(int j=i;j<=arr.length-1;j++){
                int end=j;
                //for print.
                for(int k=start;k<=end;k++){
                    System.out.print(arr[k]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
        }
    public static void main(String[] args) {
        int arr[]={2,3,4,5,6};
        subarrays(arr);
        
    }
    
}
