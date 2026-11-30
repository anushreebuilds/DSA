public class splitArray_largestSum {
      public static int optimal(int[] nums, int k) {
        int min=0;
        int max=0;
        for(int num:nums){
            min=Math.max(min,num);
            max+=num;
        }
        while(min<=max){
            int sum=min+(max-min)/2;
            if(split(nums,sum)<=k){
                max=sum-1;
            }else{
                min=sum+1;
            }
        }
        return min;
    }
    public static int split(int nums[],int sum){
        int groups=1;
        int sums=0;
        for(int num:nums){
            sums+=num;
            if(sums>sum){
                groups++;
                sums=num;
            }
        }
        return groups;
    }
    public static void main(String[] args) {
        int nums[]={7,2,5,10,8};
        int k= 2;
        System.out.println(optimal(nums,k));
    }
}
;