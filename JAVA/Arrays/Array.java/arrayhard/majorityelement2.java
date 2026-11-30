
package arrayhard;
import java.util.*;

public class majorityelement2 {
    public static ArrayList<Integer> bruteforce(int nums[]){
          
        ArrayList<Integer> ans= new ArrayList<>();
        if(nums.length == 0)
    return ans;
        int n=nums.length/3;
        for(int i=0;i<nums.length;i++){
            int count =0;
            for(int j=0;j<nums.length;j++){
                if(nums[j]==nums[i]){
                    count++;
                }
            } if(count>n && !ans.contains(nums[i])){
            ans.add(nums[i]);
            if(ans.size()==2)break;//cuz the max majority element which is greater than n/3 is 2
        }
            
        }return ans;
       
    }

    public static ArrayList<Integer> optimal(int nums[]){
        int c1=0;
        int c2=0;
       int cd1=Integer.MIN_VALUE;              //Suppose the array actually contains 0.it still works but its clean
        int cd2=Integer.MIN_VALUE;  
        for(int i=0;i<nums.length;i++){
            if(c1==0 &&  nums[i]!=cd2){
                c1++;
                cd1=nums[i];
            }
            else if(c2==0 && nums[i]!=cd1){
                c2++;
                cd2=nums[i];
            }
            else if(nums[i]==cd1){
                c1++;
            }
            else if(nums[i]== cd2){
                c2++;
            }
            else{
                c1--;
                c2--;//when we find new element we decrease vote for both cd1 and cd2
            }
        }

         c1=0;
         c2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==cd1)c1++;
            if(nums[i]==cd2)c2++;
        }

        int n=nums.length/3;
        ArrayList<Integer> ans= new ArrayList<>();
        if(c1>n){
            ans.add(cd1);
        }
        if(c2>n){
            ans.add(cd2);
        }
        return ans;

    }
    public static ArrayList<Integer> better(int nums[]){
        Map<Integer,Integer> map= new HashMap<>();// to store element->frequency
        ArrayList<Integer> ans= new ArrayList<>();//to store majority element
        int n=nums.length/3;
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer,Integer> ele :map.entrySet()){
            if(ele.getValue()>n){
                ans.add(ele.getKey());
            }
        }
        // for(int i=0;i<nums.length;i++){
        //     if(map.get(nums[i])>n && !ans.contains(nums[i])){
        //         ans.add(nums[i]);
        //         if(ans.size()==2)break;//cuz the max majority element which is greater than n/3 is 2
        //     }
        return ans;
        }
    
  
    public static void main(String[] args) {
        int nums[]= {2, 1, 1, 3, 1, 4, 2, 2, 1};
        ArrayList<Integer> result =  bruteforce( nums);
        // for(int i=0;i<result.size();i++){
        //     System.out.print(result.get(i)+" ");
        // }
        //OR
        System.out.println(result);

              ArrayList<Integer> answer =  better( nums);
              System.out.println(answer);

              System.out.println();
              ArrayList<Integer> solution = optimal(nums);
              System.out.println(solution);

    }
}
