package sorting_techniques;

public class insertionSorting {
    public static void main(String[] args) {
        int arr[]={5,4,3,1,2};
        int n=arr.length;
        insertionsort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        recursiveInsertionSort(arr,n);
         for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
    public static void insertionsort(int nums[]){

       for(int i=1;i<nums.length;i++){
        int key=nums[i];
        int j=i-1;
        while(j>=0 && nums[j]>key){//we cant use nums[i] instead of int key=nums[i]cuz we need to save our nums[i]cuz it will be overwritten
            nums[j+1]=nums[j];
            j--;
        }
        nums[j+1]=key;
       }
    }

    public static void recursiveInsertionSort(int nums[],int n){
        if (n<=1) {
            return ;
        }
        recursiveInsertionSort(nums,n-1);
        int key=nums[n-1];
        int j=n-2;
        while(j>=0 && nums[j]>key){
            nums[j+1]=nums[j];
            j--;
        }
        nums[j+1]=key;
       
    }
}
