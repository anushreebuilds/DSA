public class Longest_Subarray_pos {
    public static int bruteforce(int arr[],int k){
     
        int maxLength=0;
        for(int i=0;i<arr.length;i++){
               int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                if(sum==k){
                    maxLength=Math.max(maxLength,j-i+1);
                   //or
                   //int length =j-i+1;
                   //if(maxLength<length){
                   //maxLength=length;
                   //}
                   break;
                }else if(sum>k){
                      break;
                }
            }
        }
        return maxLength;
    }
    public static int optimal_slidingwindow(int arr[],int k){
        int l=0;
        int r=0;
        int sum=0;
        int n=arr.length;
        int maxlength=0;
        while(r<n){
            sum+=arr[r];
            while(sum>k){
                sum-=arr[l];
                l++;
            }
            if(sum==k){
                maxlength=Math.max(maxlength,r-l+1);
            }
            r++;
        }
                                  //why while and sum>k ???
                                    //we are suppose to Remove element"s" from the left "until" it becomes valid.
                                    //if we use "if" it would remove "l" once but if sum=12,k=4,arr=[4,4,4]we suppose to move "l" twice so we get back to 4
                
         return maxlength;

    }



    // Sliding Window (Positive Numbers Only)

// 1. Start with a window of one element.
// 2. Keep expanding the window by moving R.
// 3. If sum becomes greater than k,
//    keep removing elements from the left until sum <= k.
// 4. If sum == k,
//    update the maximum length.
// 5. Continue expanding by moving R.


// Why while(sum > k)?

// Because removing one element may not be enough.

// Example:

// Window = [2,2,2]
// sum = 6
// k = 2

// Remove one → sum = 4 (still too big)
// Remove another → sum = 2 ✅

// So we need a while, not an if.

    public static void main(String[] args) {
        int arr[]= {1,2,3,2,1,1,1,1};
        int k=4;
        System.out.println(bruteforce(arr,k));
        System.out.println(optimal_slidingwindow(arr,k));
    }
}
