import java.util.ArrayList;
public class leaders {
    public static void bruteforce(int nums[]){
     
        for(int i=0;i<nums.length;i++){
             boolean leader= true;
            for(int j=i+1;j<nums.length;j++){
                if(nums[j]>nums[i]){
                   leader= false;
                   break;
                }
            }if(leader){
            System.out.print(nums[i]+" ");
        }    
     } 
 }
 public static void optimal(int nums[]){
    int larele=nums[nums.length-1];
    ArrayList<Integer> ans= new ArrayList<>();
  //we already know last element is always a leader without any effort 
                                 // To handle edge cases we int larele to last element(cuz our loop starts from last ele)-->doesnt print last ele
    for(int i=nums.length-1;i>=0;i--){
        if(nums[i]>=larele){//if leaders includes duplicates then use">="
            ans.add(nums[i]);//ans.add(0,nums[i])-->this adds every ele at index 0 eventually we get ele in order without needing to reverse separately but it costs more than reversing so using while to reverse is efficient
            larele= nums[i];//or simply larele=nums[i]; works ,why? we only process if nums[i]>larele 
        }
    }
    int left=0;
    int right=ans.size()-1;
    while(left<right){
        int temp=ans.get(left);
        ans.set(left,ans.get(right));
        ans.set(right,temp);
       left++;
       right--;
    }
    System.out.println(ans);
 }
    public static void main(String[] args) {
        int nums[]={16,17,4,3,5,2};
        bruteforce(nums);
        System.out.println();
        optimal(nums);
    }
}
