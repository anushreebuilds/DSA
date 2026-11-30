package Array_Manipulation;
import java.util.*;

public class rightrotateby1 {
    public static void reverse(int arr[],int first,int last){
        while(first<last){
            int temp=arr[first];
            arr[first]=arr[last];
            arr[last]=temp;
            first++;
            last--;

        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("size");
        int s=sc.nextInt();

        int arr[]= new int[s];

        System.out.println("elements");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }

        // right rotate by 1


        // int temp=arr[arr.length-1];

        // for(int i=arr.length-1;i>0;i--){
        //     arr[i]=arr[i-1];
        // }

        // arr[0]=temp;

        // System.out.println("ans");
        // for(int i=0;i<s;i++){
        //     System.out.print(arr[i]+" ");
        // }

        //brute force


        // System.out.println("enter k");
        // int k=sc.nextInt();
        // k=k%s;

        // for(int j=0;j<k;j++){
        //     int temp =arr[s-1];

        //     for(int i=s-1;i>0;i--){
        //         arr[i]=arr[i-1];
        //     }
        //     arr[0]=temp;
        // }
        // System.out.println("ans");
        // for(int i=0;i<s;i++){
        //     System.out.print(arr[i]+" ");
        // }


        // better technique 

        // System.out.println("enter k");
        // int k=sc.nextInt();
        // k=k%s;

        // int temp[]= new int[k];

        // for(int i=0;i<k;i++){
        //     temp[i]=arr[s-k+i];
        // }

        // for(int i=s-1;i>=k;i--){
        //     arr[i]=arr[i-k];
        // }

        // for(int i=0;i<k;i++){
        //     arr[i]=temp[i];
        // }
        // System.out.println("ans =");
        // for(int i=0;i<s;i++){
        //     System.out.print(arr[i]+" ");
        // }

        System.out.println("enter k");
        int k=sc.nextInt();
        k=k%s;

        reverse(arr,s-k,s-1);
         reverse(arr,0,s-k-1);
          reverse(arr,0,s-1);

          System.out.println("answer =");
          for(int i=0;i<s;i++){
            System.out.print(arr[i]+" ");
          }

    }
}
