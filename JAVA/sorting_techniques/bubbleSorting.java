package sorting_techniques;

public class  bubbleSorting {
    public static void main(String[] args) {
        int nums[]={3,5,1,7,6,8};
        int n=nums.length;
        bubblesort(nums);
        int arr[]={1,4,3,4};
        n=arr.length;
        System.out.println();
        recursiveBubbleSort(arr,n);
         for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void bubblesort(int nums[]){
       for(int i=0;i<nums.length-1;i++){
        boolean swapped=false;
        for(int j=0;j<nums.length-1-i;j++){
            if(nums[j]>nums[j+1]){
                int temp=nums[j+1];
                nums[j+1]=nums[j];
                nums[j]=temp;
                if(!swapped){
                    return;
                }
            }
        }
       }
       for(int i=0;i<nums.length;i++){
        System.out.print(nums[i]+" ");
       }
    }

    public static void recursiveBubbleSort(int arr[],int n){
       
        if(n==1)
            return ;
        boolean swapped=false;
        for(int j=0;j<n-1;j++){
            
            if(arr[j]>arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
                swapped=true;
            }
        }
        if(!swapped)return ;

        recursiveBubbleSort(arr,n-1);

        // for(int i=0;i<n;i++){
        //     System.out.print(arr[i]+" ");       // why cant you print here?
        // }                                         // cuz,recursion functions start returning backwards.and prints whatever the array looks like while printing
    }
}

