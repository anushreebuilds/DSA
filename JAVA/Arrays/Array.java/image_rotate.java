
public class image_rotate {
    public static void bruteforce(int arr[][]){
        int n=arr.length;//row
        int m=arr[0].length;//col
        int ans[][]=new int[m][n];//visa versa

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
             
              ans[j][n - 1 - i] = arr[i][j];
              // ans[i][j]=arr[j][n-1-i];//anti clockwise
           // ans[n - 1 - j][i] = arr[i][j];//anti clockwise
           // ans[j][n - 1 - i] = arr[i][j];//clock wise
            }
        }
         for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(ans[i][j]+" ");
            }System.out.println();
        }

    }

    public static void optimal(int matrix[][]){
          int n=matrix.length;
        //transpose
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;

            }
        }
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

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                 System.out.print(matrix[i][j]+" ");
            }System.out.println();
          }
        
    }
    public static void main(String[] args) {
        int arr[][]={{1,2,3},{3,2,1},{0,1,2}};
        bruteforce(arr);
        int arr1[][]={{1,2,3},{5,3,2},{1,5,3}};
        System.out.println();
        optimal(arr1);
    }
}
