public class find_smallestDivisor {
    public static int bruteforce(int nums[],int threshold){
         int max=0;
     for(int i=0;i<nums.length;i++){
        max=Math.max(max,nums[i]);
     }

     for(int i=1;i<=max;i++){
        double sum=0;
        for(int j=0;j<nums.length;j++){
            sum+=Math.ceil((double)nums[j]/i);
        }
        if(sum<=threshold){
            return i;
        }
        }
        return -1;
    }

    public static int optimal(int nums[],int threshold){
    int max=0;
    for(int i=0;i<nums.length;i++){
        max=Math.max(max,nums[i]);
     }
      if(threshold==nums.length){
        return max;
      }
     int left=1;
     int right=max;
     while(left<=right){
        int mid=left+(right-left)/2;
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=(long)Math.ceil((float)nums[i]/mid);
        }
        if(sum<=threshold){
            right=mid-1;
        }else{
            left=mid+1;
        }
     }
     return left;    
    }

    public static void main(String[] args) {
        int nums[]={1,3,4,5,6};
        int threshold = 7;

        System.out.println(bruteforce(nums,threshold));

        System.out.println(optimal(nums,threshold));
    }
}
