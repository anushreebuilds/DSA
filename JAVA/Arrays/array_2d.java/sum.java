import java.util.*;
public class sum {
    public static void sum(int arr[][]){

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

       System.out.println("row and column size :");
       int rows=sc.nextInt();
       int cols=sc.nextInt();

       int arr[][]= new int[rows][cols];

       System.out.println("elements :");
       for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            arr[i][j]=sc.nextInt();
        }
       }

       //sum of all the elements

       int sum=0;
       for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            sum=sum+arr[i][j];

        }
       }
       System.out.println("sum of all the elements ="+ sum);


    }
    
}
