package JAVA.binary_Search_2d;

public class search_in2D_matrix2 {
    public static boolean bruteforce(int matrix[][],int target){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==target)
                    return true;
            }
        }
        return false;
    }
     public static boolean optimal(int[][] matrix, int target) {
        int n=matrix.length;
        int m=matrix[0].length;
        int row=0;
        int col=m-1;
        while(row<n && col>=0){
            if(matrix[row][col]==target)
            return true;
            else if(matrix[row][col]<target)
            row++;
            else col--;
        }
        return false;
    }
    public static void main(String[] args) {
        int matrix[][]=
        {
            {1,4,7,11,15},
            {2,5,8,12,19},
            {3,6,9,16,22},
            {10,13,14,17,24},
            {18,21,23,26,30}
        };
        int target=34;
        System.out.println(bruteforce(matrix,target));
        System.out.println(optimal(matrix,target));
    }
}
