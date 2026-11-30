package JAVA.binary_search;

public class search_insertion {
    public static int bruteforce(int nums[],int x){
        int n=nums.length-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=x){
                return i;
            }
        }
        return n;
    }
     public static int optimal(int[] nums, int x) {
        int ans=nums.length;
        int left=0;
        int right=nums.length-1;
        while(left<=right){
            int mid=left +(right-left)/2;
            if(nums[mid]>=x){
                ans=mid;
              right=mid-1;
            }else{
                left=mid+1;
            }
           }
           return ans;
    }
    public static void main(String[] args) {
        int nums[]={1,2,2,2,3,6,7};
        int x=2;
        System.out.println(bruteforce(nums,x));
        System.out.println(optimal(nums,x));
    }
}
