
import java.util.*;
public class MajorityElement {
    public static int bruteforce(int arr[]){
        int k=arr.length/2;
        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
                if(count>k){
                    return arr[i];
                }
            }
        }return -1;
    }

    public static int hashMap(int arr[]){
         HashMap<Integer,Integer> map=new HashMap<>();
         int n=arr.length/2;

         for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }else{
                map.put(arr[i],1);
            }
         }
         for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])>n){
            return arr[i];
            }
         }return -1;
    }

    public static int boyer_moore(int arr[]){
         
        int count =0;
        int candidate =0;
        for(int i=0;i<arr.length;i++){
            if(count ==0){
                candidate = arr[i];
                count =1;
            }else if(arr[i]==candidate){
                count++;
            }else{
                count--;
            }
            
        }
        
        // Step 2: Verify candidate
    count = 0;

    for(int i = 0; i < arr.length; i++) {
        if(arr[i] == candidate) {
            count++;
        }
    }

    if(count > arr.length / 2) {
        return candidate;
    }

    return -1;
    
}
    

    
    public static void main(String[] args) {
        int arr[]={2,4,5,1,3,9};
       System.out.println(bruteforce(arr));
       System.out.println(hashMap(arr));
       System.out.println(boyer_moore(arr));
    }
}
