import java.util.*;
public class addition {
    public static void array(){

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter row and column size (both the matrix must be same size) :");
        int rows=sc.nextInt();
        int cols=sc.nextInt();

        int A[][]= new int[rows][cols];
         int B[][]= new int[rows][cols];

          int Z[][]= new int[rows][cols];

          System.out.println("elements od 1st matrix :");
          for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
            A[i][j]=sc.nextInt();
          }
        }

           System.out.println("elements od 2nd matrix :");
          for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
            B[i][j]=sc.nextInt();
          }
        }

          
           System.out.println("Adiition of 2 matrix =");
          for(int i=0;i<rows;i++){
            for(int j=0;j <cols;j++){
                Z[i][j]=A[i][j]+B[i][j];
                System.out.print(Z[i][j]+" ");
            }System.out.println();
          }
    }
    
}
