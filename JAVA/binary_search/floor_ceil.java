public class floor_ceil {
    public static int[] bruteforce(int nums[],int target){
        int floor=-1;
        int ceil=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                floor=nums[i];
                ceil=nums[i];
                break;
            }else if(nums[i]<target){
                floor=nums[i];
            }else{
                ceil=nums[i];
                break;
            }
        }
         return new int[]{floor,ceil};

    }
    public static int[] optimal(int nums[],int target){
        int floor=-1;
        int ceil=-1;
        int left=0;
        int right=nums.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(target==nums[mid]){
                floor=nums[mid];
                ceil=nums[mid];
                break;
            }
            else if(nums[mid]>target){
                ceil=nums[mid];
                right=mid-1;
            }else{
                floor=nums[mid];
                left=mid+1;
            }
        }
        return new int[]{floor,ceil};

    }
    public static void main(String[] args) {
        int nums[]={1,2,2,3,4,4};
        int target=0;
        System.out.println("returns values");
        int result[]=optimal(nums,target);
        for(int i=0;i<result.length;i++){
            System.out.println(result[i]);
        }
        System.out.println();

        System.out.println("returns value ");
         int ans[]=bruteforce(nums,target);
        for(int i=0;i<ans.length;i++){
            System.out.println(ans[i]);
        }
        
        
        
    }
}
