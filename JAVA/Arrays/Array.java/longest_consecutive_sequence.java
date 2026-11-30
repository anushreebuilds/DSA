import java.util.*;
public class longest_consecutive_sequence {
    public static boolean linearsearch(int nums[],int x){
        for(int i=0;i<nums.length;i++){
            if(nums[i]==x){
                return true;
            }
        }return false;
    }
    public static int  bruteforce(int nums[]){
        if(nums.length==0){
            return 0;
        }
       int longestcons=1;
       
       for(int i=0;i<nums.length;i++){
        int count=1;
        int n=nums[i];
        while(linearsearch(nums,n+1)==true){
            n +=1;
            count++;
        }
        longestcons=Math.max(count,longestcons);
    }
    return longestcons;
    }

    public static int better(int nums[]){
        if(nums.length==0){
            return 0;
        }
      Arrays.sort(nums);
        int longest=1;
         int count=1;
        for(int i=0;i<nums.length-1;i++){
            
            if(nums[i+1]-nums[i]==1){
                count++;
            }else if(nums[i+1]-nums[i]==0){
                continue;
            }else{
                count =1;
            }
            longest=Math.max(count,longest);
        }
        return longest;
    }
    public static int optimal(int nums[]){//hashsetc
        if(nums.length==0){
            return 0;
        }
        HashSet<Integer> set= new HashSet<>();
       
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int longest=1;
       for(int n:set) {// for(int i=0;i<nums.length;i++) //dont traverse in array travers in set if not lc would give time exceed error and why? cuz of the duplicates
            int count=1;
            if(!set.contains(n-1)){
                while(set.contains(n+1)){
                    count++;
                    n++; 
                }
                longest=Math.max(longest,count);
            }
        }return longest;
    }
    public static void main(String[] args) {
        int nums[]={3,75,8,3,4,6,5,4,1};
        System.out.println(bruteforce(nums));
        System.out.println(better(nums));
        System.out.println(optimal(nums));
    }
}
