package JAVA.binary_Search_2d;

public class find_peakElement2 {
     public static void bruteforce(int[][] mat) {
        int rows=mat.length;
        int cols=mat[0].length;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                int up=-1;
                if(i>0){
                    up=mat[i-1][j];
                }
                int down =-1;
                if(i+1<rows){
                    down=mat[i+1][j];
                } 
                int left=-1;
                if(j>0){
                    left=mat[i][j-1];
                }
                int right=-1;
                if(j+1<cols){
                    right=mat[i][j+1];
                }

                if(mat[i][j]>up && mat[i][j]>down && mat[i][j]>left && mat[i][j]>right){
                    System.out.println(i + "," + j);
                    return;
                }
            }
        }
    }
     public static int[] optimal(int[][] mat) {
        int rows=mat.length;
        int cols=mat[0].length;
       int low=0;
       int high=cols-1;
       while(low<=high){
        int mid=low+(high-low)/2;

        int index=-1;
        int maxele=-1;
        for(int i=0;i<rows;i++){
            if(mat[i][mid]>maxele){
                maxele=mat[i][mid];
                index=i;
            }
        }
        int left=-1;
        int right=-1;
        if(mid>0){
            left=mat[index][mid-1];
        }
        if(mid+1<cols){
            right=mat[index][mid+1];
        }
        if(mat[index][mid]>left && mat[index][mid]>right){
            return new int[]{index,mid};
        }else if(mat[index][mid]<left){
            high=mid-1;
        }else low=mid+1;
       }
       return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        int mat[][]={{10,20,15},{21,30,14},{7,16,32}};
        bruteforce(mat);
        int res[]= optimal(mat);
        System.out.println(res[0]+","+res[1]);
    }
}
