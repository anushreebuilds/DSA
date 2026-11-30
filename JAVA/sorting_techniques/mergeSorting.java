package sorting_techniques;
import java.util.ArrayList;

public class mergeSorting {
public static void main(String[] args) {
    int nums[]={5,4,3,1,2,3,8};
    divide(nums,0,nums.length-1);
    for(int i=0;i<nums.length;i++){
        System.out.print(nums[i]+" ");
    }
}
public static void divide(int nums[],int low,int high){
    if(low>=high)
        return;
    int mid =low+(high-low)/2;
    divide(nums,low,mid);
    divide(nums,mid+1,high);

    conquer(nums,low,mid,high);
}
public static void conquer(int nums[],int low,int mid,int high){
     int left=low;
     int right=mid+1;
     ArrayList<Integer> ans= new ArrayList<>();

     while(left<=mid && right<=high){
        if(nums[left]<=nums[right]){
            ans.add(nums[left]);
            left++;
        }else{
            ans.add(nums[right]);
            right++;
        }
     }
     while(left<=mid){
        ans.add(nums[left]);
        left++;
     }
     while(right<=high){
        ans.add(nums[right]);
        right++;
     }

     for(int i=0;i<ans.size();i++){
        nums[i+low]=ans.get(i);
     }
    }
}