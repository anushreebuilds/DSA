package arrayhard;
import java.util.*;
public class count_no_of_subarray_with_xor {
    public static int bruteforce(int nums[],int x){
        int count=0;
        for(int i=0;i<nums.length;i++){
            int xor=0;
            for(int j=i;j<nums.length;j++){
                xor^=nums[j];
                if(xor==x){
                    count++;
                }
            }
        }
        return count;
    }

    public static int optimal(int nums[],int x){
        int count=0;
        int xor=0;
        Map<Integer,Integer> map= new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
              xor^=nums[i];
              if(xor==x)count++;
              int target=xor^x;
              if(map.containsKey(target)){
                count+=map.get(target);
              }
               map.put(xor,map.getOrDefault(xor,0)+1);
        }
        return count;
    }
    public static void main(String[] args) {
        int nums[]={4, 2, 2, 6, 4};
        int x=6;
        System.out.println(bruteforce(nums,x));

        System.out.println();

        System.out.println(optimal(nums,x));
    }
}
