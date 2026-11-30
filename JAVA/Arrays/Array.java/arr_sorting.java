import java.util.*;
public class arr_sorting{
    // public static int sort(int arr[],int size){
    //  for(int i=0;i<arr.length-1;i++){
    //         if(arr[i+1]>arr[i]){
    //             return 0;
    //         }
    //     }
    //             return 1;
            
    //     }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("size");
        int size= sc.nextInt();

        int arr[]= new int[size];

        System.out.println("elements");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        // int result= sort(arr,size);

    //           if(result ==1){
    //     System.out.println("arr is sorted");
    //   }else{
    //     System.out.println("arr is not sorted");
    //   }

        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                   arr[i]=arr[i]^arr[j];
                   arr[j]=arr[i]^arr[j];
                   arr[i]=arr[i]^arr[j];

                    
                }

            }
            
        }
        System.out.println("sorted =");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        
    }
       
       
    }
