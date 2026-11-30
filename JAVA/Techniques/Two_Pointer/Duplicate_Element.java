package Two_Pointer;
import java.util.*;
public class Duplicate_Element {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("size :");
        int s= sc.nextInt();

        int arr[]= new int[s];

        System.out.println("elements :");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        int j=0;
          
        for(int i=1;i<arr.length;i++){
            if(arr[i]!=arr[j]){
                j++;
                arr[j]=arr[i];
                 

            }
        }
        System.out.println("duplicate element removed array :");
        for(int i=0;i<j+1;i++){  //j+1 is the no. of unique numbers
            System.out.println(arr[i]);
        }

    }
    
}
