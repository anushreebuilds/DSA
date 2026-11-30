import java.util.Arrays;

public class aggressiveCows {
    public static int optimal(int nums[],int k){
         Arrays.sort(nums);
        int min=1;
        int max=nums[nums.length-1]-nums[0];
         
        while(min<=max){
            int distance=min+(max-min)/2;
            if(cowsPlaced(nums,k,distance)==true){
               
               min=distance+1;
            }else{
                max=distance-1;
            }
        }
        return max;
    }
    public static boolean cowsPlaced(int nums[],int k,int distance){
        int cows=1;
        int lastDistance=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]-lastDistance>=distance){
                cows++;
                lastDistance=nums[i];
            }
            if(cows>=k){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int nums[]={0,3,4,9,7,10};
        int k=3;
        System.out.println(optimal(nums,k));
    }
}
