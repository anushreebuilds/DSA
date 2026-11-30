import java.util.Scanner;

public class sum_of_rows {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter row and column size :");
        int rows=sc.nextInt();
         int cols=sc.nextInt();

         int arr[][]= new int[rows][cols];

         System.out.println("enter elements :");
         for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=sc.nextInt();
            }
        }

        //  row sum 3

        
        
        
        //for(int i=0;i<rows;i++){
        //     int  sum=0;
        //     for(int j=0;j<cols;j++){
        //       sum= sum+arr[i][j];
        //     }
        //      System.out.println("row sum="+sum);
            
        // }


        //column sum

        // for(int j=0;j<cols;j++){
        //     int sum=0;
        //     for(int i=0;i<rows;i++){
        //         sum=sum+arr[i][j];
        //     }
        //     System.out.println("colum sum of"+ j + "="+ sum );

        // }
       

     }
}
