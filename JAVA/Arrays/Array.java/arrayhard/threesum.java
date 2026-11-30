  package arrayhard;
  import java.util.*;
  

public class threesum {

    public static Set<List<Integer>> bruteforce(int nums[]){
        Set<List<Integer>> set= new HashSet<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    if(nums[i]+nums[j]+nums[k]==0){
                        List<Integer> temp = new ArrayList<>();
                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[k]);
                        Collections.sort(temp);
                        set.add(temp);
                  
                    }
                  
                }
            }
        }return set;

    }

    public static List<List<Integer>> better(int nums[]){
        Set<List<Integer>> set = new HashSet<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            Set<Integer> ans= new HashSet<>();
            for(int j=i+1;j<n;j++){
                int third=-(nums[i]+nums[j]);
                if(ans.contains(third)){
                    List<Integer> temp=new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(third);
                   

                    Collections.sort(temp);
                    set.add(temp);
                }    ans.add(nums[j]);
            }
        }return new ArrayList<>(set);
    }

        public static List<List<Integer>> optimal(int nums[]){
             Arrays.sort(nums);
    List<List<Integer>> ans= new ArrayList<>();
    for(int i=0;i<nums.length;i++){
        if(i>0 && nums[i]== nums[i-1])continue;
        int l=i+1;
        int r=nums.length-1;
        while(l<r){
            int sum=nums[i]+nums[l]+nums[r];
            if(sum==0){
              List<Integer> temp= new ArrayList<>();
              temp.add(nums[i]);
              temp.add(nums[l]);
              temp.add(nums[r]);
              ans.add(temp);
              l++;
              r--;

              while(l<r && nums[l]==nums[l-1])l++;
              while(l<r && nums[r]==nums[r+1])r--;


            }
            else if(sum<0)l++;
            else r--;
        }
    }   return ans;
 
        }

    

    public static void main(String[] args) {
        int arr[]={1,3,1,1,-3,-3,-1,0};

        Set<List<Integer>> ans=bruteforce(arr);
        System.out.println(ans);

        System.out.println();

        List<List<Integer>> answer=better(arr);
        System.out.println(answer);

        System.out.println();

        List<List<Integer>> result=better(arr);
        System.out.println(result);

    }
}

