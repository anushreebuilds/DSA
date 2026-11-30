
import java.util.*;

public class unionOfTwoArray {
    public static ArrayList<Integer> union_brute(int arr1[],int arr2[]){
          ArrayList<Integer> ans= new ArrayList<>();

        for(int i=0;i<arr1.length;i++){
            if(!ans.contains(arr1[i])){
            ans.add(arr1[i]);
         }
        }

         for(int j=0;j<arr2.length;j++){
            if(!ans.contains(arr2[j])){
            ans.add(arr2[j]);
         }
        }
        return ans;

    }

    public static ArrayList<Integer> union_optimal(int arr1[],int arr2[]){
            ArrayList<Integer> ans= new ArrayList<>();

            
         int i=0;
         int j=0;

         while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                if(ans.isEmpty()||ans.get(ans.size()-1) != arr1[i]){
                    ans.add(arr1[i]);
                }i++;
            }

            else if(arr1[i]>arr2[j]){
                if(ans.isEmpty() || ans.get(ans.size()-1) != arr2[j]){
                    ans.add(arr2[j]);
                }
                j++;
            }

            else if(arr1[i]==arr2[j]){
                if(ans.isEmpty() || ans.get(ans.size()-1) != arr1[i]){
                    ans.add(arr1[i]);
                }i++;
                j++;
           }
        }
            while(i<arr1.length){
                if(ans.isEmpty() || ans.get(ans.size()-1) != arr1[i]){
                    ans.add(arr1[i]);
                }i++;
            }

            while(j<arr2.length){
                if(ans.isEmpty() || ans.get(ans.size()-1) != arr2[j]){
                    ans.add(arr2[j]);
                }j++;
            }
            return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("array1 and array2 size");
        int s1=sc.nextInt();
        int s2=sc.nextInt();

        int arr1[]=new int[s1];
         int arr2[]=new int[s2];

         System.out.println("arr1 elements");
         for(int i=0;i<s1;i++){
            arr1[i]=sc.nextInt();
         }

           System.out.println("arr2 elements");
         for(int j=0;j<s2;j++){
            arr2[j]=sc.nextInt();
         }

       System.out.println(union_brute(arr1,arr2));

         System.out.println(union_optimal(arr1,arr2));
    }
    
}
