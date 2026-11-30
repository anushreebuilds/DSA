package JAVA.binary_search;

public class lowerbound {
    public static int bruteforce(int nums[],int target){
        int x=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=target)
                return i;
        }
        return x;
    }
     public static int optimal(int[] arr, int target) {
        // code here
        int ans=arr.length;
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            int mid=left + (right-left)/2;
            if(arr[mid]>=target){
                ans=mid;
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int nums[]={1,3,4,4,5,6,7};
        int target=3;
        System.out.println(bruteforce(nums,target));
        System.out.println(optimal(nums,target));
    }
}
//for upper bound just look for strictly greater element than target
