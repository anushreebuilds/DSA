package Array_Manipulation;
import java.util.*;

public class LeftrotatebyK {
    public static void reverse(int arr[],int left,int right){
        while(left<right){
            int  temp=arr[left];
            arr[left]=arr[right];
             arr[right]=temp;
            left++;
            right--;

        }

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("size");
        int s=sc.nextInt();

        int arr[]=new int[s];

        System.out.println("elements");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        // brute force technique-------------------------------------
        
        
        // System.out.println("enter k times to rotate by left");
        // int k=sc.nextInt();
        //     k=k%arr.length;

        //     for(int i=0;i<k;i++){
        //         int temp=arr[0];

        //         for(int j=0;j<arr.length-1;j++){
        //             arr[j]=arr[j+1];
        //         }
        //         arr[arr.length-1]=temp;
        //     }
            
        //     System.out.println("answer :");
        //     for(int j=0;j<arr.length;j++){
        //         System.out.print(arr[j]+" ");
        //     }



        //better approach----------------------------------------------
  

        //  System.out.println("enter k times to rotate by left");
        // int k=sc.nextInt(); 
        // k = k % s;

        // int temp[] = new int[k];

        
        // for(int i = 0; i < k; i++) {
        //     temp[i] = arr[i];
        // }

       
        // for(int i = 0; i < s - k; i++) {
        //     arr[i] = arr[i + k];
        // }

        
        // for(int i = 0; i < k; i++) {
        //     arr[s - k + i] = temp[i];
        // }


       
        

        //optimal solution


        System.out.println("enter k times to rotate by left");
        int k=sc.nextInt();
        k=k%s;

        reverse(arr,0,k-1);
        reverse(arr,k,s-1);
        reverse(arr,0,s-1);

        System.out.println("answer =");
        for(int i=0;i<s;i++){
            System.out.print(arr[i]+" ");
        }
    } 
    
}
