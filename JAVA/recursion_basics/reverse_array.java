package JAVA.recursion_basics;

public class reverse_array {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,3,5};
       reverse(arr, 0, arr.length-1);
         for(int i=0;i<arr.length;i++){
             System.out.print(arr[i]+" ");
        }
    }
   public static void reverse(int nums[],int left,int right){
    if(left>right)
        return ;
    int temp=nums[left];
    nums[left]=nums[right];
    nums[right]=temp;
    reverse(nums,left+1,right-1);
   }

}
