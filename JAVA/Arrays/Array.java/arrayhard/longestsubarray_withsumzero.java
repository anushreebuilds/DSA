package arrayhard;
import java.util.*;

public class longestsubarray_withsumzero {

    public static int bruteforce(int nums[]){
        int max=0;
        if(nums.length==0)
            return 0;
        for(int i=0;i<nums.length;i++){
            int sum=0;
            for(int j=0;j<nums.length;j++){
                sum=sum+nums[j];
                if(sum==0){
                 max=Math.max(max,j-i+1);
                }
            }
        }return max;

    }

    public static int optimal(int nums[]){
        int max=0;
        Map<Integer,Integer> map= new HashMap<>();
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(sum==0){
                max=i+1;
            }else if(map.containsKey(sum)){
                max=Math.max(max,map.get(sum)-i);
            }else{
                map.put(sum,i);
            }
        }return max;
    }
    public static void main(String[] args) {
        int arr[]={1,0,-1,2,-2,3,-3,3};
        System.out.println(bruteforce(arr));

        System.out.println();

        System.out.println(optimal(arr));
    }
}
