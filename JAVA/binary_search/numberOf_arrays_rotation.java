public class numberOf_arrays_rotation {
    public static int bruteforce(int nums[]){
        int min=nums[0];
        int mindex=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<min){
                min=nums[i];
                mindex=i;
            }
        }
        return mindex;
    }
    public static int optimal(int nums[]){
         int left=0;
    int right=nums.length-1;
    while(left<right){
        int mid=left+(right-left)/2;
        if(nums[mid]>nums[right]){
            left=mid+1;
        }else{
            right=mid;
        }
    }
    return left;
    }
    public static void main(String[] args) {
        int nums[]={4,5,6,7,8,1,2,3};

        System.out.println(bruteforce(nums));

        System.out.println(optimal(nums));
    }
}
