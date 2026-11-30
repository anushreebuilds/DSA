public class Max_consecutive_1s {
    public static int optimal(int nums[]){
         int maxCount =0;
         int count =0;
        for(int i=0;i<nums.length;i++){
             if(nums[i]==1){
              count++;
            }else{
                count=0;
            }
            if(maxCount<count){
                maxCount =count;
            }
        }return maxCount;
    
    }
    public static int bruteforce(int nums[]){
         int max=0;
    for(int i=0;i<nums.length;i++){
        int count=0;
        for(int j=i;j<nums.length;j++){
            if(nums[j]==1){
            count++;
            max=Math.max(max,count);
            }
            else{
                count=0;
                break;
            }
        }
    }
    return max;
    }
    public static void main(String[] args) {
        int nums[]={1,1,1,0,1,1,1,1,0,1,1};
        System.out.println(optimal(nums));
        System.out.println();
        int res=bruteforce(nums);
        System.out.println(res);
    }
}
