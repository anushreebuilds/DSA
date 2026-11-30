import java.util.*;
public class count_even_odd {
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

         int even =0;
         int odd=0;
         for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(arr[i][j]%2 ==0){
                    even++;

                }else{
                    odd++;
                }
            }
        }System.out.println("count of even ="+ even + "count of odd ="+ odd);
    
}
}