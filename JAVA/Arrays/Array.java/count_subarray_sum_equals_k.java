import java.util.*;

public class count_subarray_sum_equals_k {
    public static void bruteforce(int nums[],int n){
        int count=0;
        //to print subarray
          System.out.println("suarray :");
        for(int i=0;i<nums.length;i++){
            int sum=0;
            for(int j=i;j<nums.length;j++){
                sum+=nums[j];
                if(sum==n){
                    count++;
                    //print subarray 
                    for(int z=i;z<=j;z++){
                        System.out.print(+nums[z]+" ");
                    }System.out.println();
                }
            }
        }System.out.println("count = "+count);
    }
    public static int optimal(int nums[],int k){
         HashMap<Integer,Integer> map=new HashMap<>();
       map.put(0,1);//why ? ->this accounts for subarrays that start from index0 and sumto k directly
       int prefixsum=0;
       int count=0;
       for(int i=0;i<nums.length;i++){
        prefixsum +=nums[i];
        int previoussum=prefixsum-k;
        if(map.containsKey(previoussum)){
            count+=map.get(previoussum);
        }
        map.put(prefixsum,map.getOrDefault(prefixsum,0)+1);//getOrDefault means ->Give me the value if the key exists; otherwise, give me this default value
                //or
            // if(map.containsKey(prefix)){
            //map.put(prefix, map.get(prefix) + 1);
             //}
             //else{
            // map.put(prefix, 1);
            //}
            } 
       return count;
    }
    public static void main(String[] args) {
        
        int n=4;
       int nums[]={1,2,3,-3,2,5,-1,6};
       bruteforce(nums,n);

       System.out.println();
        int nums1[]={1,2,3,-3,2,5,-1,6};
       System.out.println("count = " + optimal(nums1, n));
    }
}
