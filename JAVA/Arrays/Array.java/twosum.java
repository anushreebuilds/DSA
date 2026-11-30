import java.util.HashMap;
import java.util.Arrays;
public class twosum {
    public static int[] bruteforce(int arr[],int target){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if( arr[i]+arr[j]==target){
                    return new int[]{i,j};
                }
            }
        }return new int[]{-1,-1};
    }

    public static int[] better(int arr[],int target){
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int needed=target-arr[i];
            if(map.containsKey(needed)){
                return new int[]{map.get(needed),i};
            }
                map.put(arr[i],i);
            
        }return new int[]{-1,-1};
    }

    public static int[] optimal(int arr[],int target){
       Arrays.sort(arr);
        int l=0;
        int r=arr.length-1;
       

        while(l<r){
            int sum=arr[l]+arr[r];
        if(sum==target){
            return new int[]{arr[l],arr[r]};
        }
        else if(sum<target){
            l++;
        }
        else if(sum>target){
            r--;
        }
       
    } return new int[]{-1,-1};
}
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int target=5;
        int ans[]=bruteforce(arr,target);
        System.out.println(ans[0]+" "+ans [1]);

         int ans1[]=better(arr,target);
        System.out.println(ans1[0]+" "+ans1 [1]);

         int ans2[]=better(arr,target);
        System.out.println(ans2[0]+" "+ans2 [1]);
    }
    
}
