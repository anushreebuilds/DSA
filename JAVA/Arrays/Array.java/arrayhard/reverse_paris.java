package arrayhard;

import java.util.ArrayList;
import java.util.List;

public class reverse_paris {

     public static int bruteforce(int[] nums) {
    
         int count=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if((long)nums[i]>((long)nums[j]*2))count+=1;
            }
        }
        return count;
    }



    public static int optimal(int[] nums) {
      return mergesort(nums,0,nums.length-1);
     }


     public static int mergesort(int nums[],int low,int high){
        if(low>=high){
            return 0;
        }
    int count=0;
        int mid=(low+high)/2;

       count+= mergesort(nums,low,mid);
       count+= mergesort(nums,mid+1,high);
       count+= countpairs(nums,low,mid,high);
        merge(nums,low,mid,high);

        return count;
     }

     public static  int countpairs(int nums[],int low,int mid,int high){
        int j=mid+1;
        int count=0;

        for(int i=low;i<=mid;i++){
            while(j<=high && nums[i]>nums[j]*2L){
                j++;
            }
            count+=j-(mid+1);
        }
        return count;
     }


     public static void merge(int nums[],int low,int mid,int high){
        int i = low;
         int j = mid+1;
         List<Integer> temp = new ArrayList<>();
         while(i<=mid && j<=high){
            if(nums[i]<=nums[j]){
                temp.add(nums[i]);
                i++;
            }else{
                temp.add(nums[j]);
                j++;
            }
         }
         while(i<=mid){
            temp.add(nums[i]);
            i++;
         }
         while(j<=high){
            temp.add(nums[j]);
            j++;
         }

         for(int k=low;k<=high;k++){
            nums[k]=temp.get(k-low);
         }
     }

    public static void main(String[] args) {
        int nums[]={1,3,2,3,1};
        System.out.println(bruteforce(nums));

        System.out.println(optimal(nums));
    }
}
