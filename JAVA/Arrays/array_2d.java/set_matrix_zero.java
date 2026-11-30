import java.util.*;
public class set_matrix_zero {
    public static void bruteforce_using_arraylist(int arr[][]){
        ArrayList<Integer> rows= new ArrayList<>();     // to store cell containing 0 rows
          ArrayList<Integer> cols= new ArrayList<>();   // to store cell containing 0 cols
        int n=arr.length;       //row length
        int m=arr[0].length;    //col length

        //to get cell having 0s
          for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]==0){
                    rows.add(i);
                    cols.add(j);
                }
            }
          }
          
          for(int k=0;k<rows.size();k++){
            int row=rows.get(k);
            int col=cols.get(k);
            //make rows 0
            for(int i=0;i<m;i++){
                arr[row][i]=0;
            }
            //make cols 0
            for(int j=0;j<n;j++){
                arr[j][col]=0;
            }

          }
          for(int i=0;i<arr.length;i++){
    for(int j=0;j<arr[0].length;j++){
        System.out.print(arr[i][j]+" ");
    }
    System.out.println();
}
    }
   
public static void bruteforce(int arr[][]){
    int n=arr.length;
    int m=arr[0].length;
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            //if the cell is zero
            if(arr[i][j]==0){
                // Mark entire row as -1 (except zeros)
                for(int cols=0;cols<m;cols++){
                   if(arr[i][cols]!=0){
                    arr[i][cols]=-1;
                   } 
                }
                  // Mark entire column as -1 (except zeros)
                for(int row=0;row<n;row++){
                    if(arr[row][j]!=0){
                        arr[row][j]=-1;
                    }
                }
            }
        }
    }
      // Second pass: replace -1 with 0
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(arr[i][j]==-1){
                arr[i][j]=0;
            }
        }
    }
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print(arr[i][j]+" ");
        }System.out.println();
    }
}

public static void better(int arr[][]){
    int n=arr.length;
    int m=arr[0].length;
    //creating new marker array for rows and cols
    int row[]= new int[n];
    int col[]=new int[m];

    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(arr[i][j]==0){
                row[i]=1;
                col[j]=1;
            }
        }
    }
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(row[i]==1||col[j]==1){
                arr[i][j]=0;
            }
        }
    }

    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print(arr[i][j]+" ");
        }System.out.println();
    }


}

public static void optimal(int arr[][]){
    int n=arr.length; //row size
    int m=arr[0].length; //col size
    //variable to keep track of if col 0 contains 0
    int col0=1;
    //to mark 
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(arr[i][j]==0){
                arr[i][0]=0;
                    if(j !=0){
                    arr[0][j]=0;
                }else{
                    col0=0;
                }
            }
        }
    }
//start from 1,cuz we will handle marked row and col next
    for(int i=1;i<n;i++){
        for(int j=1;j<m;j++){
            if(arr[i][0]==0||arr[0][j]==0){
                arr[i][j]=0;
            }
        }
    }
    //1st row=0
    if(arr[0][0]==0){
        for(int j=0;j<m;j++){
            arr[0][j]=0;
        }
    } 
    //1st col=0
    if(col0==0){
        for(int i=0;i<n;i++){
            arr[i][0]=0;
        }
    }

    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print(arr[i][j]+" ");
        }System.out.println();
    }
}
    public static void main(String[] args) {
        int arr1[][]={{1,2,3},{5,7,3},{0,9,6}};
        int arr2[][]={{1,2,3},{5,7,3},{0,9,6}};
        int arr3[][]={{1,2,3},{5,7,3},{0,9,6}};
        int arr4[][]={ {1, 2, 0},{4, 5, 8},{6, 0, 7}};

        
        bruteforce_using_arraylist(arr1);
        System.out.println();
        bruteforce(arr2);
        System.out.println();
            better(arr3);
            System.out.println();
            optimal(arr4);
        
    }
}
