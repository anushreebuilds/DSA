import java.util.*;

public class sortcolors {
    public static int[] better(int nums[]){
        int count0s=0;
        int count1s=0;
        int count2s=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                count0s++;
            }else if(nums[i]==1){
                count1s++;
        }else{
            count2s++;
        }
    }
    int index=0;
    while(count0s>0){
        nums[index]=0;
        index++;
        count0s--;
    }
     while(count1s>0){
        nums[index]=1;
        index++;
        count1s--;
    }
     while(count2s>0){
        nums[index]=2;
        index++;
        count2s--;
    }
    return nums;
 }
    public static void optimal(int nums[]){
    int low=0;
    int mid=0;
    int high=nums.length-1;
      while(mid<=high){
        if(nums[mid]==0){
            int temp=nums[low];
            nums[low]=nums[mid];
            nums[mid]=temp;
            mid++;
            low++;
        }
        else if(nums[mid]==1){
            mid++;
        }else if(nums[mid]==2){
            int temp=nums[mid];
            nums[mid]=nums[high];
            nums[high]=temp;
            high--;
        }
      }
    }
    public static void main(String[] args) {
        int nums[]={2,1,0,2,1,0,0,1,2};
        int ans[]=better(nums);
        for(int i=0;i<nums.length;i++){
            System.out.print(ans[i]+" ");
        }
        System.out.println();

             for(int i=0;i<nums.length;i++){
                 System.out.print(nums[i]+" ");
             }  
    }
}

