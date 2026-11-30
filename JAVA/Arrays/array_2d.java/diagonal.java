import java.util.Scanner;

public class diagonal {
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

       //diagonal reverse 
       
        // for(int j=cols-1;j>=0;j--){
        //     System.out.println(arr[j][j]);
        // }


       
       //diagonal 
       
    //    for(int j=0;j<cols;j++){
    //         System.out.println(arr[j][j]);
    //     }


    // matrix reverse both row and column wise

    // for(int i=rows-1;i>=0;i--){
    //     for(int j=cols-1;j>=0;j--){
    //         System.out.print(arr[i][j]+" ");

    //     }System.out.println();
    // }


    //secondary diagonal

    
    //  for (int i = 0, j = cols - 1; i<rows && j>=0; i++, j--) {
    //    System.out.println(arr[i][j]);
    // }


        
    

}
}