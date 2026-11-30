package JAVA.binary_Search_2d;
public class search_in2D_matrix {
     public static boolean bruteforce(int[][] matrix, int target) {
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==target){
                    return true;
                }
            }
        }
        return false;
    }
     public static boolean better(int[][] matrix, int target) {
      int rows=matrix.length;
      int cols=matrix[0].length;
        int row=0;
        int col=cols-1;
        while(row<rows && col>=0){
            if(target==matrix[row][col]){
                return true;
            }
            else if(target>matrix[row][col]){
                row++;
            }else{
                col--;
            }
        }
        return false;
    }
     public static boolean optimal(int[][] matrix, int target) {
      int rows=matrix.length;
      int cols=matrix[0].length;
      int low=0;
      int high=rows*cols-1;
      while(low<=high){
        int mid=low+(high-low)/2;
        int row=mid/cols;
        int col=mid%cols;
        if(matrix[row][col]==target){
            return true;
        }else if(matrix[row][col]<target){
            low=mid+1;
        }else{
            high=mid-1;
        }
      }
      return false;
    }
    public static void main(String[] args) {
        int matrix[][]={{1,3,5},{6,9,10},{14,56,77}};
        int target=35;
        System.out.println(bruteforce(matrix,target));
        int target1=77;
        System.out.println(better(matrix,target1));
        System.out.println(optimal(matrix,target1));
    }
}
