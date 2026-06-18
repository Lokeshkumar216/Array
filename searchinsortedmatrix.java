public class searchinsortedmatrix {
    public static boolean search(int matrix[][],int key){
        int row=0,col=matrix.length-1;
        while(row<matrix.length && col>=0){
        if(matrix[row][col]==key){
            System.out.println("key found at:"+"("+row+","+col+")");
            return true;
        } else if(key>matrix[row][col]){
            row++;
        }else{
            col--;
        }}
        System.out.println("Key not found!");
        return false;
    }
    public static void main(String[] args) {
        int matrix[][]={{1,2,3},{4,5,6},{7,8,9}};
        search(matrix, 3);
    }
    
}
