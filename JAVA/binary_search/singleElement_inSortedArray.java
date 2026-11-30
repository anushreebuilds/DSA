public class singleElement_inSortedArray {
    public static void bruteforce(int nums[]){
        int element=0;
        for(int i=0;i<nums.length;i++){
            int count=0;
            for(int j=0;j<nums.length;j++){
                if(nums[i]==nums[j])
                    count++;
            }
            if(count==1)
                element=nums[i];
        }
        System.out.println(element);
    } 
    public static void better(int nums[]){
        int xor=0;
        for(int i=0;i<nums.length;i++){
            xor^=nums[i];
        }
        System.out.println(xor);
    }

    public static void optimal(int nums[]){
    //     int left=0;
    //    int right=nums.length-1;
    //    while(left<right){
    //     int mid=left+(right-left)/2;
    //     if(mid%2 != 0){
    //         if(nums[mid]==nums[mid-1]){
    //             left=mid+1;
    //         }else{
    //             right=mid-1;
    //         }
    //      }
    //      else{
    //         if(nums[mid]==nums[mid+1]){
    //             left=mid+1;
    //         }else{
    //             right=mid;
    //         }
    //      }
    //  }
    //    System.out.println(nums[left] );  

   
     int left=0;
     int right=nums.length-1;
     while(left<right){
        int mid=left +(right-left)/2;

        if(mid%2 !=0){
            mid--;
        }
        if(nums[mid]==nums[mid+1]){
            left=mid+2;        // make sure every iteration moves left or right so the search range becomes smaller. If neither pointer moves, you can get an infinite loop and TLE.
        }else
        right=mid;
     }
    System.out.println(nums[left]); 
}
    

    public static void main(String[] args) {
        int nums[]={1,1,2,3,3};
        bruteforce(nums);

        better(nums);

        optimal(nums);
    }
}
