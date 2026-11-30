public class search_in_rotatedSorted1 {
    public static void bruteforce(int nums[],int target){
        int ans=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target)
                ans=i;
        }
        System.out.println(ans);
    }
    public static int optimal(int nums[],int target){
        int left=0;
        int right=nums.length-1;
        int idx=-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target)
            return mid;

            if(nums[mid]>=nums[left]){
                if(nums[left]<=target && target<nums[mid]){
                    right=mid-1;
                }else{
                    left=mid+1;
                }
            }
            else {
                if(nums[mid]<target && target<=nums[right]){
                    left=mid+1;
                }else{
                    right=mid-1;
                }
            }
        }
        return idx;
    }
    public static void main(String[] args) {
        int nums[]={6,7,8,1,2,3,4,5};
        int target=5;
        bruteforce(nums,target);

        System.out.println();
        
        System.out.println(optimal(nums,target));
    }
}
