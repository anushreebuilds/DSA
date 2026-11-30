package arrayhard;
import java.util.*;

public class foursum {
    public static List<List<Integer>> bruteforce(int nums[],int target){

    
      int n=nums.length;
        Set<List<Integer>> ans= new HashSet<>();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    for(int l=k+1;l<n;l++){
                        if(nums[i]+nums[j]+nums[k]+nums[l]==target){
                            List<Integer> temp= new ArrayList<>();
                            temp.add(nums[i]);
                            temp.add(nums[j]);
                            temp.add(nums[k]);
                            temp.add(nums[l]);
                            Collections.sort(temp);
                            ans.add(temp);
                        }
                    }
                }
            }
        }
        return new ArrayList<>(ans);
    }


    public static List<List<Integer>> better(int nums[],int target){
         int n=nums.length;
        Set<List<Integer>> ans= new HashSet<>();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                Set<Integer> set= new HashSet<>();
                for(int k=j+1;k<n;k++){
                    long sum= (long)nums[i]+nums[j]+nums[k];//this overflow an int? yes ,soinitalize with long
                 long four=(long)target-sum;
                 if(four<=Integer.MAX_VALUE && four>=Integer.MIN_VALUE && set.contains((int)four)){//"Is this number small enough to fit inside an int?",if yes (int)four

                    List<Integer> temp= new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    temp.add((int)four);
                    Collections.sort(temp);
                    ans.add(temp);
                        }
                        set.add(nums[k]);
                    }
                }
          }
        return new ArrayList<>(ans);
    }


     public List<List<Integer>> optimal(int[] nums, int target) {
        Arrays.sort(nums);
       List<List<Integer>> ans = new ArrayList<>();
       int n= nums.length;
       for(int i=0;i<n;i++){
        if(i>0 && nums[i]==nums[i-1])continue;
        for(int j=i+1;j<n;j++){
            if( j>i+1 && nums[j]==nums[j-1])continue;
            int l=j+1;
            int r=n-1;
          
            while(l<r){
                  long sum=(long)nums[i]+nums[j]+nums[l]+nums[r];
                if(sum==target){
                    List<Integer> temp = new ArrayList<>();
                        temp.add(nums[i]);
                          temp.add(nums[j]);
                            temp.add(nums[l]);
                              temp.add(nums[r]);
                              ans.add(temp);
                              l++;
                              r--;
                              while(l<r && nums[l]==nums[l-1])l++;
                              while(l<r && nums[r]==nums[r+1])r--;

                }else if (sum>target)r--;
                else l++;
            }

        }
       }
       return ans;
       
    }
   
    



    public static void main(String[] args) {
        int arr[]={1,0,-1,0,-2,2};
        int target=0;
        List<List<Integer>> answer= bruteforce(arr,target);
        System.out.println(answer);

        System.out.println();

         List<List<Integer>> solution= bruteforce(arr,target);
         System.out.println(solution);

         System.out.println();

        
         List<List<Integer>> result= bruteforce(arr,target);
         System.out.println(result);

    }
}


//overflow concept
// If a value doesn't fit in an int:

// Java does not throw an exception.
// Java does not clamp it to Integer.MAX_VALUE.
// Java wraps around, producing a seemingly random int.

// That's exactly why we use long for the calculation and check the range before converting back to int.