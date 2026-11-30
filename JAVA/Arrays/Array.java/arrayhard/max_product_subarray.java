package arrayhard;

public class max_product_subarray {
     public static int bruteforce(int[] nums) {
        int maxproduct=nums[0];
        for(int i=0;i<nums.length;i++){
            int product =1;
            for(int j=i;j<nums.length;j++){
                product*=nums[j];
                maxproduct=Math.max(product,maxproduct);
            }
            
        }
        return maxproduct;
    }

    public static int optimal1(int nums[]){
        int max=nums[0];
        int min=nums[0];
        int res= nums[0];
        for(int i=1;i<nums.length;i++){
            int tempmax=Math.max(nums[i],Math.max(max*nums[i],min*nums[i]));
              int tempmin=Math.min(nums[i],Math.min(max*nums[i],min*nums[i]));
              max=tempmax;
              min=tempmin;
              res=Math.max(res,max);
        }
        return res;
    }

    public static int optimal1better(int[] nums) {
       int maxp=nums[0];
       int minp=nums[0];
       int res=nums[0];
       for(int i=1;i<nums.length;i++){
        int curr=nums[i];
        if(curr<0){
            int temp=maxp;
            maxp=minp;
            minp=temp;
        }
        maxp=Math.max(maxp*nums[i],curr);
        minp=Math.min(minp*nums[i],curr);
       
        res=Math.max(res,maxp);
       }
    return res;
    }

      public static int optimal2(int[] nums) {
       int ans=Integer.MIN_VALUE;
       int n=nums.length;
       int prefix=1;
       int suffix=1;
       for(int i=0;i<n;i++){
        if(prefix==0)prefix=1;
        if(suffix==0)suffix=1;
        prefix*=nums[i];
        suffix*=nums[n-1-i];
        ans=Math.max(ans,Math.max(prefix,suffix));
       }return ans;
    }

    public static void main(String[] args) {
        int nums[]={2,3,-1,2};
        System.out.println(bruteforce(nums));

        System.out.println();

        System.out.println(optimal1(nums));

        System.out.println();

        System.out.println(optimal1better(nums));


        System.out.println();

        System.out.println(optimal2(nums));


    }
}
