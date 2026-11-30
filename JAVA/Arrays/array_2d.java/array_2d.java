import java.util.*;
public class array_2d{
    public static void array(int arr[]){

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter size");
        int rows= sc.nextInt();
        int cols= sc.nextInt();

        int arr[][]=new int[rows][cols];

        System.out.println("enter elements: ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=sc.nextInt();
            }
        }
   
        // TO PRINT MATRIX


        // System.out.println("2d array =");
        // for(int i=0;i<rows;i++){
        //     for(int j=0;j<cols;j++){
        //         System.out.print(arr[i][j] +" ");
        //     }System.out.println();
        // }


        //TO PRINT INDEX

        // System.out.println("enter the element to search its index");;
        // int x=sc.nextInt();

        // for(int i=0;i<rows;i++){
        //     for(int j=0;j<cols;j++){
        //         if(x==arr[i][j]){
        //             System.out.println("element fount at ("+i +"," + j+")");
        //         }
        //     }
        // }



        // TO PRINT ELEMENT


        // System.out.println("enter the row and column address of an element : ");
        // int r=sc.nextInt();
        // int c=sc.nextInt();
        // System.out.println("element found ="+ arr[r][c]);


        // TO PRINT ONLY ONE ROW

        // System.out.println("enter which row to print :");
        // int r=sc.nextInt();

        //  System.out.println("only one rows =");
        //  for(int j=0;j<cols;j++){
        //    System.out.print(arr[r][j]+" ");
        // }


        // TO PRINT ONLY ONE COLUMN

        // System.out.println("enter the column number to print :");
        // int c=sc.nextInt();
        // System.out.println("only one column = ");
        // for(int i=0;i<rows;i++){
        //     System.out.println(arr[i][c]);
        // }

        // TO PRINT 2 ROWS

        // System.out.println("enter the 2 rows to print :");
        // int r1=sc.nextInt();
        //  int r2=sc.nextInt();

        //  System.out.println("two rows to be print = ");
        //  for(int j=0;j<cols;j++){
        //     System.out.print(arr[r1][j] +" ");    
        //  }System.out.println();

        //  for(int j=0;j<cols;j++){
        //      System.out.print(arr[r2][j]+" ");
        //     }

        

    }
    
}