public class find_peakElement{
    public static int bruteforce(int nums[]){

    // for(int i=0;i<nums.length;i++){
    // if((i==0||nums[i]>nums[i-1])&& (i==nums.length-1||nums[i]>nums[i+1]))
    //     return i;
    // } this works
        if (nums.length == 1) {
                return 0;
            }
     for(int i=0;i<nums.length;i++){
        if(i==0 && nums[i]>nums[i+1])
        return i;
        else if(i==nums.length-1 && nums[i]>nums[i-1])
        return i;
        else if(nums[i]>nums[i+1] && nums[i]>nums[i-1])
        return i;
    }
      return -1;
    }
    public static int optimal1(int nums[]){
         if(nums.length==1){
            return 0;
        }
        if(nums[0]>nums[1]){
            return 0;
        }
        if(nums[nums.length-1]>nums[nums.length-2]){
            return nums.length-1;
        }
        int left=1;
        int right=nums.length-2;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]>nums[mid+1]&&nums[mid]>nums[mid-1]){
                return mid;
            }
            else if(nums[mid]<nums[mid+1]){
                left=mid+1;
            }else if(nums[mid]<nums[mid-1]){
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        return -1;
    }
    
    public static int optimal2(int nums[]){
          int left=0;
      int right=nums.length-1;
      while(left<right){
        int mid=left+(right-left)/2;
        if(nums[mid]<nums[mid+1]){
            left=mid+1;
        }else{
            right=mid;
        }
      }
      return left; //0r right
    }
    public static void main(String[] args) {
        int nums[]={5,4,3,2,1};
        System.out.println(bruteforce(nums));

        System.out.println(optimal1(nums));

        System.out.println(optimal2(nums));
    }
}