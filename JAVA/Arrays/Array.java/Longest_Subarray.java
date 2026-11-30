import java.util.HashMap;
public class Longest_Subarray {
    public static int bruteforce(int arr[],int k){
        int maxlen=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum=sum+arr[j];
                if(sum==k){
                    maxlen=Math.max(maxlen,j-i+1);
                    
                }
            }
        }return maxlen;
    }
    public static int optimal_prefix_hashmap(int arr[],int k){
        
         HashMap<Integer,Integer> prefixsum = new HashMap<>();
         int currentprefixsum=0;
         int maxlength=0;
         for(int i=0;i<arr.length;i++){
            prefixsum.put(0,-1);//when currentprefixsum==k we look for previousprefixsum(i.e :0)
            currentprefixsum+=arr[i];
            int previousprefixsum=currentprefixsum-k;
            if(prefixsum.containsKey(previousprefixsum)){
                maxlength=Math.max(maxlength,i-(prefixsum.get(previousprefixsum)));
            } 
            if(!prefixsum.containsKey(currentprefixsum)){//why not else? why sepaarte if again?
                                                            //cuz since we need longest subarray we only update/add new prefixsum once so that we get longest subarray
                prefixsum.put(currentprefixsum,i);
            }

         }
         return maxlength;

    }
    public static void main(String[] args) {
        int arr[]={2,3,1,3,4,6 };
        int k=7;
        System.out.println(bruteforce(arr,k));
        System.out.println(optimal_prefix_hashmap(arr,k));
    }
}
