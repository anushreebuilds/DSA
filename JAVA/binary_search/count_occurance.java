public class count_occurance {

    public static int bruteforce(int nums[],int target){
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                count++;
            }
        }
        return count;
        
    }

    public static int optimal(int arr[],int target){

        int left=0;
        int right=arr.length-1;
        int upper=arr.length;
        while(left<=right){
            int mid=left +(right-left)/2;
             
             if(arr[mid]>target){
                 upper=mid;
                 right=mid-1;
                 
             }else{
                 left=mid+1;
             }
        }
        
        
        int lower=arr.length;
        left=0;
        right=upper-1;//code searches for the upper bound first, then limits the lower-bound search to the portion before it
        while(left<=right){
            int mid=left+(right-left)/2;
            if(arr[mid]>=target){
                lower=mid;
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        
        if(lower ==arr.length || arr[lower]!=target){
            return 0;
        }
        
        return upper-lower;
    }
    public static void main(String[] args) {
        int nums[]={1,2,3,3,3,3,3,4,4,4,5,5};
        int target=8;

        System.out.println(bruteforce(nums,target));

        System.out.println(optimal(nums,target));
    }
}
