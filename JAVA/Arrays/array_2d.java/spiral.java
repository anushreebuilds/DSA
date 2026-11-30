import java.util.ArrayList;
import java.util.List;

public class spiral {
    public static List<Integer> spiralprint(int matrix[][]){
         int n=matrix.length;//row
        int m=matrix[0].length;//col

        int top=0;
        int right=m-1;
        int bottom=n-1;
        int left=0;
        ArrayList<Integer> ans= new ArrayList<>();

        while(top<=bottom && left<=right){
            //top
            for(int j=left;j<=right;j++){
                ans.add(matrix[top][j]);
            }
            top++;
            //right
            if(left<=right){
                for(int i=top;i<=bottom;i++){
                    ans.add(matrix[i][right]);
                }right--;
                //bottom
                if(top<=bottom){
                    for(int x=right;x>=left;x--){
                        ans.add(matrix[bottom][x]);
                    }bottom--;
                    //left
                    if(left<=right){
                     for(int k=bottom;k>=top;k--){
                      ans.add(matrix[k][left]);
                    }left++;
                    }
                }
            }
        }return ans;
        
    }
    public static int[][] spiralarray(int n){
         int matrix[][]=new int[n][n];
        int top=0;
        int right=n-1;
        int bottom=n-1;
        int left=0;
        
        int num=1;
        while(left<=right && top<=bottom){
            //top
            for(int i=left;i<=right;i++){
                matrix[top][i]=num;
                num++;
            }top++;//if we did top++ inside the for loop,we would move to next row for each iteration
        
        //right
        for(int j=top;j<=bottom;j++){
            matrix[j][right]=num;
            num++;
        }right--;
    
    //bottom
    if(top<=bottom){
        for(int x=right;x>=left;x--){
            matrix[bottom][x]=num;
            num++;
        }bottom--;
    }
    //left
    if(left<=right){
        for(int y=bottom;y>=top;y--){
            matrix[y][left]=num;
            num++;
        }left++;
    }
}return matrix;
    }
    public static void main(String[] args) {
        int arr[][]={{1,2,3},{3,2,1},{0,2,1}};
        List<Integer> result = spiralprint(arr);
        System.out.println(result);

       
        //  int ans[][]=spiralarray(3);
        //  for(int i=0;i<ans.length;i++){
        //     for(int j=0;j<ans.length;j++){
        //         System.out.print(ans[i][j]+" ");
        //     }System.out.println();
        //  }
    }
}
   

        