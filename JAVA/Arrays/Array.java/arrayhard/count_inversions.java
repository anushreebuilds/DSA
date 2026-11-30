package arrayhard;
import java.util.*;

public class count_inversions {
    public static int bruteforce(int nums[]) {
    int count = 0;

    for(int i = 0; i < nums.length; i++) {
        for(int j = i + 1; j < nums.length; j++) {

            if(nums[i] > nums[j]) {
                count++;
            }
        }
    }

    return count;
}

public static int mergesort(int nums[],int low,int high){
    if(low>=high)
        return 0;
    int count=0;
    
    int mid=(low+high)/2;
    count+= mergesort(nums, low, mid);
    count+=mergesort(nums, mid + 1, high);

    count+= merge(nums, low, mid, high);

    return count;

}
public static int merge(int nums[],int low,int mid,int high){
    int i=low;
    int j=mid+1;
    //to count inversions 
    int count=0;
    List<Integer> ans = new ArrayList<>();
    
    while(i<=mid && j<=high){
        if(nums[i]<=nums[j]){
            ans.add(nums[i]);
            i++;
        }else{
            ans.add(nums[j]);
            j++;
            count+=mid-i+1;  //The current right element is smaller than nums[i]
                              //  Since the left half is sorted, it is also smaller than EVERY remaining element on the left. 
                              // Count all those remaining left elements."
        }
    }

    while(i<=mid){
        ans.add(nums[i]);//remaining left elements
        i++;
    }
    while(j<=high){
        ans.add(nums[j]);//remaining right elements
        j++;
    }

    for(int k=low;k<=high;k++){
        nums[k]=ans.get(k-low);//k = position in original array
                                // k - low = corresponding position in temporary list
    }
    return count;
}

public static int count_inversion(int nums[]){
   return mergesort(nums,0,nums.length-1);
    
}
    public static void main(String[] args) {

    int nums[] = {5, 4, 3, 2, 1};

    int result = bruteforce(nums);

    System.out.println("Number of inversions = " + result);

    int res = count_inversion(nums);
    System.out.println("Number of inversions = " + res);
}
}
