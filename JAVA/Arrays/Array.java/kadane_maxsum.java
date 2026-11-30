public class kadane_maxsum {
    public static int bruteforce(int nums[]){
           int maxsum=nums[0];
        for(int i=0;i<nums.length;i++){
            int sum=0;
            for(int j=i;j<nums.length;j++){
                sum+=nums[j];
                maxsum=Math.max(maxsum,sum);
            }
        }return maxsum;
    } 
    public static int kadanes(int nums[]){
      int maxsum=nums[0];
      int sum=0;
      for(int i=0;i<nums.length;i++){
        sum+=nums[i];
        maxsum=Math.max(maxsum,sum);
        sum=Math.max(sum,0);
      }return maxsum;
    }
    public static void subarray(int nums[]){
    

    int startTemp = 0;   // Temporary starting index
    int start = 0;       // Final starting index
    int end = 0;         // Final ending index

    int maxsum = nums[0];
    int sum = 0;

    for (int i = 0; i < nums.length; i++) {

        // If we're starting a new subarray,
        // remember its starting index.
        if (sum == 0) {
            startTemp = i;
        }

        sum += nums[i];

        // Found a better maximum sum
        if (sum > maxsum) {
            maxsum = sum;
            start = startTemp;
            end = i;
        }

        // Current subarray is hurting us,
        // so start fresh from the next index.
        if (sum < 0) {
            sum = 0;
        }
    }

    System.out.println("Maximum Sum = " + maxsum);

    System.out.print("Subarray = ");
    for (int i = start; i <= end; i++) {
        System.out.print(nums[i] + " ");
    }
}
    
    public static void main(String[] args) {
        int nums[]={-2,1,-2,4,-1,2,1,-5,4};

        System.out.println(bruteforce(nums));
        System.out.println(kadanes(nums));
        subarray(nums);
    }
}

