public class search_in_rotatedSorted2 {
    public static boolean bruteforce(int nums[],int target){
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target)
               
            return true;    
        }
       return false;
    }
    
    public static boolean optimal(int[] nums, int target) {
        int left=0;
        int right=nums.length-1;
        boolean found=false;
        while(left<=right){
            int mid=left +(right-left)/2;
            if(nums[mid]==target){
                return true;
            }
             
             if(nums[mid]==nums[left] && nums[mid]==nums[right]){
                left++;
                right--;
                continue;
             }

            else if(nums[mid]>=nums[left]){
                if(nums[left]<=target && target<nums[mid]){
                    right=mid-1;
                }else{
                    left=mid+1;
                }
            }
            else{
                if(nums[mid]<target && target<=nums[right]){
                    left=mid+1;
                }else{
                    right=mid-1;
                }
            }
        }
        
        return found;
    }
    
    public static void main(String[] args) {
        int nums[]={3,3,3,3,3,3,1,2,2,2,3};
        int target=1;

        System.out.println(bruteforce(nums, target));

        System.out.println(optimal(nums,target));
    }
}
