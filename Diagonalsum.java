public class Diagonalsum {
    public static int sum(int matrix[][]){
        int sum=0;
        //sum of primary diagonal
        for(int i=0;i<matrix.length;i++){
            sum+=matrix[i][i];
            //secondary diagonal
            if(i!=matrix.length-1-i){
                sum+=matrix[i][matrix.length-1-i];
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        int matrix[][]={{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(sum(matrix));
    }
    
}
