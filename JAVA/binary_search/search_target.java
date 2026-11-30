package JAVA.binary_search;

public class search_target {
    public static int binarysearch(int nums[],int k){
        int left=0;
        int right=nums.length-1;
        while(left<=right){
            int mid=left +(right-left)/2;
            if(nums[mid]==k)
                return mid;
            else if(nums[mid]>k)
                right=mid-1;
            else
                left=mid+1;
        }
        return -1;
    }
    public static boolean recursive_search(int nums[],int left,int right,int k){
        if(left>right){
            return false;
        }
        int mid=left +(right-left)/2;
        
            if(nums[mid]==k)
                return true;
        
        else if(nums[mid]>k)
            return recursive_search(nums,left,mid-1,k);
        else 
            return recursive_search(nums,mid+1,right,k);
        
    }
    public static void main(String[] args) {
        int nums[]={1,2,3,8,9,10,17,27,99};
        int k=9;

        System.out.println(binarysearch(nums,k));
        System.out.println(recursive_search(nums,0,nums.length-1,k));
    }
}
