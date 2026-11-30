
import java.util.*;

public class IntersectionOfTwoArrays {
    public static ArrayList<Integer> brute_intersect(int arr1[],int arr2[]){
        ArrayList<Integer> ans = new ArrayList<>();
        boolean visited[]=new boolean[arr2.length];

        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr2.length;j++){
                if(arr1[i]==arr2[j] && !visited[j]){
                    ans.add(arr1[i]);
                    visited[j]=true;
                    break;       // if arr1=[2,2,2] and arr2=[2,2] 
                    //   without break arr2 of 1st ele matches arr1 as well as it matches 2nd ele of arr2

                }
            }
        }
        return ans;

    }
    public static ArrayList<Integer> optimal_Intersection(int arr1[],int arr2[]){
        ArrayList<Integer> ans = new ArrayList<>();
        int i=0;
        int j=0;
        while(i < arr1.length && j < arr2.length){
            if(arr1[i]>arr2[j]){
                j++;
            }else if(arr1[i]<arr2[j]){
                i++;
            }else{
                ans.add(arr1[i]);
                i++;
                j++;
            }
            
        }return ans;
    }

       public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("array 1 and array 2 size");
        int s1=sc.nextInt();
        int s2=sc.nextInt();

        int arr1[]= new int[s1];
        int arr2[]= new int[s2];

        System.out.println("elements of array 1 and array 2");
        for(int i=0;i<s1;i++){
            arr1[i]=sc.nextInt();
        }

         for(int j=0;j<s2;j++){
            arr2[j]=sc.nextInt();
        }

            System.out.println(brute_intersect(arr1,arr2));

             System.out.println( optimal_Intersection(arr1,arr2));

        
    }
    
}
 
    

