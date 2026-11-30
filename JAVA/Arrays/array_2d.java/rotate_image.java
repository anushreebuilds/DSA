public class rotate_image{
    public static void main(String[] args) {
        int matrix[][]={
        {1,2,2,3},
        {4,5,5,6},
        {7,7,8,9},
        {8,8,7,6}};
        int n=matrix.length;

       
        //180degree
       
       //reverse
       for(int i=0;i<n;i++){
        int left=0;
        int right=n-1;
        while(left<right){
            int temp=matrix[i][left];
            matrix[i][left]=matrix[i][right];
            matrix[i][right]=temp;
            left++;
            right--;
        }
        
       }

       //order of row change 
         int top = 0;
        int bottom = n - 1;

        while(top < bottom) {

            int[] temp = matrix[top];
            matrix[top] = matrix[bottom];
            matrix[bottom] = temp;

            top++;
            bottom--;
        }
       for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            System.out.print(matrix[i][j]+" ");
        }
        System.out.println();
       }
    }
}