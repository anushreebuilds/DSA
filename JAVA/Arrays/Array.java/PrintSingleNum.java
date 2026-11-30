import java.util.*;
public class PrintSingleNum {
    public static int xor_approach(int arr[]){
        int xor=0;
        for(int i=0;i<arr.length;i++){
            xor^=arr[i];
        }
        return xor;
    }
    public static int bruteforce(int arr[]){
       
        for(int i=0;i<arr.length;i++){
             int count=0;             // we need count to be 0 each time
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count ++;
                }
            }
            if(count ==1){
            return arr[i];
        }
        }
        
        return -1;
    }
    
    public static int optimal_hashmap(int arr[]){

        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                 map.put(arr[i],map.get(arr[i])+1);
            }else{
                map.put(arr[i],1);
            }
        }
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1){
                return arr[i];
            }
            }return -1;
    }
    public static void main(String[] args) {
        int arr[]={1,2,2,1,3};
        System.out.println(xor_approach(arr));
        System.out.println(bruteforce(arr));
        System.out.println(optimal_hashmap(arr));
    }
}
