import java.util.*;
public class rev_Arr {
    public static void seclar(int arr[]){
      // int left=0;
      // int right =arr.length-1;
    //    while(left<right){
    //     arr[left]=arr[left]^arr[right];
    //    arr[right]=arr[left]^arr[right];
    //     arr[left]=arr[left]^arr[right];
    //     left++;
    //     right--;

    //    }
    for(int i=0,j=arr.length-1;i<j;i++,j--){
       
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        
    }

       for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
       }
         
    }
   public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    
    System.out.println("enter the size");
    int size=sc.nextInt();

        int arr[]=new int[size];

        System.out.print("elements");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        seclar(arr);

    }
    
}
