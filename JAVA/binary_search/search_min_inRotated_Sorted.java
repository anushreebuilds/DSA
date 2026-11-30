public class search_min_inRotated_Sorted {
    public static int bruteforce(int nums[]){
        int min=Integer.MAX_VALUE;//can int nums[0]
        for(int i=0;i<nums.length;i++){
            if(nums[i]<min){
                min=nums[i];
            }
        }
        return min;
    }

    public static int optimal1(int nums[]){
        int left=0;
        int right=nums.length-1;

        int min=Integer.MAX_VALUE;//can int nums[0]
        while(left<=right){
            int mid=left +(right-left)/2;
            if(nums[left]<=nums[mid]){
                min=Math.min(min,nums[left]);
                left=mid+1;
            }else{
                min=Math.min(min,nums[mid]);
                right=mid-1;
            }
        }
        return min;
    }

    public static int optimal2(int nums[]){
        int left=0;
        int right=nums.length-1;
        while(left<right){
            int mid=left + (right-left)/2;
            if(nums[mid]>nums[right]){
                left=mid+1;
            }else
                right=mid;
        }
        return nums[left];
    }
    public static void main(String[] args) {
        int nums[]={4, 5, 6, 7, 0, 1, 2};

        System.out.println(bruteforce(nums));

        System.out.println(optimal1(nums));

        System.out.println(optimal2(nums));

    }
}
