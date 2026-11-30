
    
import java.util.*;

public class MissingNumber {
    public static int brute_force(int arr[]){
       
        for(int i=0;i<=arr.length;i++){
             boolean found = false;//Because every time we search for a new number, we must assume it hasn't been found yet.
                                    //f you declared it outside the outer loop, once it became true, 
                                    // it would stay true for all future iterations, which would be incorrect.
            for(int j=0;j<arr.length;j++){
                if(i == arr[j]){
                    found = true;
                    break;
                }
            }
            if(!found){
                return i;
            }
            
        }return -1;

    }

    public static ArrayList<Integer> ToReturnAllMissingnums(int arr[]){
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<=arr.length;i++){
            boolean found =false;
            for(int j=0;j<arr.length;j++){
                if(i == arr[j]){
                    found= true;
                    break;
                }
            }
        
            if(!found){
                ans.add(i);
            
            }
        }
        return ans;
    }
    public static int betterapproach(int arr[]){
        int hash[]= new int[arr.length+1];

        for(int i=0;i<arr.length;i++){
            hash[arr[i]] =1;
        }

        for(int i=0;i<=arr.length;i++){
            if(hash[i]==0){
                return i;
            }
        }
        return -1;
    }

     public static int optimal(int arr[]){
        int n=arr.length;
        int expected_sum= n*(n+1)/2;
        int actual_sum =0;


        for(int i=0;i<arr.length;i++){
            actual_sum= actual_sum+arr[i];
        }
        int sum=expected_sum-actual_sum;
        return sum;
      
     }
     public static int optimal2(int arr[]){
        int xor=0;
        for(int i=0;i<arr.length;i++){
            xor=xor^i;
            xor=xor^arr[i];
        }xor=xor^arr.length;
        return xor;
     }
    public static void main(String[] args) {
      
        int arr[]={2,1,3,4};
        System.out.println(brute_force(arr));
         System.out.println(ToReturnAllMissingnums(arr));
         System.out.println(betterapproach(arr));
         System.out.println(optimal(arr));
         System.out.println(optimal2(arr));
    }
    
}


