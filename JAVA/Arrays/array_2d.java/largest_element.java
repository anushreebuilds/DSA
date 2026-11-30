import java.util.*;
public class largest_element {
    public static void larele(int arr[][]){

    }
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

            //largest element
            int max=arr[0][0];

            System.out.println("Largest element =");
            for(int i=0;i<rows;i++){
                for(int j=0;j<cols;j++){
                    if(arr[i][j]>max){
                       max=arr[i][j];
                    }
                }
            }System.out.println(max);
         

    }
    
}
