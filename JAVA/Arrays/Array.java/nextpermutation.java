public class nextpermutation {
    public static void optimal(int nums[]){
        int pivot=-1;

        for(int i=nums.length-2;i>=0;i--){   //why nums.length-2 cuz we are comparing nums[i] and nums[i+1]
            if(nums[i]<nums[i+1]){
                pivot=i;
                break;          //if not it would continue checking all the remaining elements but we only need first smallest element 
            }
        }

        if(pivot==-1){
            reverse(nums,0,nums.length-1);
            System.out.println(nums);
            return ;
        }

        for(int i=nums.length-1;i>pivot;i--){
            if(nums[i]>nums[pivot]){
                swap(nums,i,pivot);
                break;
            }
        }
        reverse(nums,pivot+1,nums.length-1);   // after swapping the pivot with the number that is first bigger than pivot we dont reverse that element again we swap from pivot +1
         
    }



    public static void swap(int nums[],int i,int j){  // helper swap function
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
    public static void reverse(int nums[],int left,int right){    //helper reverse function
        while(left<right){
            swap(nums,left,right);
            left++;
            right--;
        }
    }




    public static void followup(int nums[]){
        int pivot=-1;
       for(int i=nums.length-2;i>=0;i--){
            if(nums[i]>nums[i+1]){
                pivot =i;
                break;
            }
       }
       if(pivot==-1){
        reverse(nums,0,nums.length-1);
        System.out.println(nums);
        return;
       }

       for(int i=nums.length-1;i>pivot;i--){
        if(nums[i]<nums[pivot]){
            int temp=nums[i];
            nums[i]=nums[pivot];
            nums[pivot]=temp;
            break;
        }
       }

       reverse(nums,pivot+1,nums.length-1);
       
    }
    public static void main(String[] args) {
    int nums[] = {1,4,5,3,2};

    optimal(nums);

    for(int i = 0; i < nums.length; i++){
        System.out.print(nums[i] + " ");
    }

    System.out.println();
    
    int num[]={1,5,2,3,4};
    followup(num);

    for(int i=0;i<num.length;i++){
        System.out.print(num[i]+" ");
    }
}
}
