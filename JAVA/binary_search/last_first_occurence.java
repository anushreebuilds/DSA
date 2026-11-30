public class last_first_occurence {
    public static void bruteforce(int nums[],int target){
        int first=-1;
        int last=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
               if (first==-1) {
                first=i;
               }
            last=i;
            }
        }
        System.out.println("first:" + first + " last:"+last);
    }
    public static int[] optimal_modified_binarySearch_Approach(int nums[],int target){
         int left=0;
        int right=nums.length-1;
        int first=-1;
       
        while(left<=right){
            int mid=left+(right-left)/2;
            
            if(nums[mid]==target){
                first=mid;
                right=mid-1;
            }else if(nums[mid]<target) {
               left=mid+1;
            }else{
                right=mid-1;
            }
        }

        left=0;
        right=nums.length-1;
        int last=-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                last=mid;
                left=mid+1;
            }else if(nums[mid]<target){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        return new int[]{first,last};
    }

    public static int optimal_lowerBound(int nums[],int target){
        int first=nums.length;
        int left=0;
        int right=nums.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]>=target){
                first=mid;
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        return first;
    }

    public static int optimal_upperBound(int nums[],int target){
        int last=nums.length;
        int left=0;
        int right=nums.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]>target){
                last=mid;
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        return last;
    }

      public static int[] optimal_bound_approach(int[] nums, int target) {
        int first = optimal_lowerBound(nums, target);

        if (first == nums.length || nums[first] != target)
            return new int[]{-1, -1};

        int last = optimal_upperBound(nums, target) - 1;
        return new int[]{first, last};
    }
    public static void main(String[] args) {
        int nums[]={1,3,3,3,4,4,4,5};
        int target=4;
        bruteforce(nums,target);
        
        System.out.println();
        
        System.out.println("first and last ");
        int result[]= optimal_modified_binarySearch_Approach(nums,target);
        for(int i=0;i<result.length;i++){
            System.out.println(result[i]);
        }

        System.out.println();

        System.out.println("first and last =");
        int ans[]=optimal_bound_approach(nums, target);
        for(int i=0;i<ans.length;i++){
            System.out.println(ans[i]);
        }
        
    }
}
