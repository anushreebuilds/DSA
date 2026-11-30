import java.util.*;
public class multiplication {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);


        System.out.println("row and col size :");
        int row1=sc.nextInt();
          int col1=sc.nextInt();
            int row2=sc.nextInt();
              int col2=sc.nextInt();

              int A[][]=new int[row1][col1];
                  int B[][]=new int[row2][col2];
                     int res[][]=new int[row1][col2];

                 System.out.println("1st and 2nd matrix elements :");
                  for(int i=0;i<row1;i++){
                    for(int j=0;j<col1;j++){
                    A[i][j]=sc.nextInt();
                  }
                }

                   for(int i=0;i<row2;i++){
                     for(int j=0;j<col2;j++){
                    B[i][j]=sc.nextInt();
                  }
                }

                  if(row2==col1){
                    for(int i=0;i<row1;i++){
                        for(int j=0;j<col2;j++){
                            int sum=0;
                            for(int k=0;k<col1;k++){
                                sum=sum+A[i][k]*B[k][j];
                                
                            }
                            res[i][j]=sum;
                             System.out.print(res[i][j]+" ");
                        }
                    } System.out.println();
                  }

    }
}