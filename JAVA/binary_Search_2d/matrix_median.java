package JAVA.binary_Search_2d;
import java.util.*;

public class matrix_median {
    public static int bruteforce(int matrix[][]){
    int m=matrix.length;
      int n=matrix[0].length;
      int arr[]=new int[n*m];
      int k=0;
      for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
            arr[k]=matrix[i][j];
            k++;
        }
      }
      Arrays.sort(arr);
      int mid=(n*m)/2;
      return arr[mid];
    }
     public static int optimal(int[][] mat) {
        int m=mat.length;
        int n=mat[0].length;
        
        int low=mat[0][0];
        int high=mat[0][n-1];
        
        for(int i=0;i<m;i++){
            low=Math.min(low,mat[i][0]);
            high=Math.max(high,mat[i][n-1]);
        }
        
        int k=(n*m)/2;
        
        while(low<high){
            int mid=low+(high-low)/2;
                int count=0;
            for(int i=0;i<m;i++){
                count += upperbound(mat[i],mid);
            }
            
            if(count>k){
                high=mid;
            }else{
                low=mid+1;
            }
        }
         return high;     
    }
    public static int upperbound(int row[],int target){
        int low=0;
        int high=row.length;
        while(low<high){
            int mid=low+(high-low)/2;
            if(row[mid]>target){
                high=mid;
            }else{
                low=mid+1;
            }
        }
        return high;
    }
    //m and n are odd so multiplying two odd results odd
    //If there is m x n matrix then total element is m*n. and If there m*n element then the median will have m*n/2 element before it and after it And median will be on the (m*n/2)+1 index

    //Define the search space. low = minimum in first col, high = max. in last col
    //get the mid and lets assume it to be median then find how many numbers in the matrix is smaller than and equal to this assumed median(let's say K)
    //If this K <= m*n/2 it means the median should be on right side
    //If this K>m*n/2 it means median should be on the left side
    //and when low<=high condition violates the low will point to the median
    public static void main(String[] args) {
        int matrix[][]={
            {2, 4, 9},
            {3, 6, 7},
            {4, 7, 10}
        };

        System.out.println(bruteforce(matrix));
        System.out.println(optimal(matrix));
    }
}
