public class book_allocation {
     public static int optimal(int[] nums, int m) {
        if(m>nums.length){
            return -1;
        }
        long min=0;
        long max=0;
        for(int i:nums){
            min=Math.max(min,i);
            max+=i;
        }
        while(min<=max){
            long allocation=min+(max-min)/2;
            if(students(nums,allocation)<=m){
                max=allocation-1;
            }else{
                min=allocation+1;
            }
        }
        return (int)min;
    }
    public static int students(int nums[],long allocation){
        int student=1;
        long curralloc=0;
        for(int i:nums){
            if(curralloc+i>allocation){
                student++;
                curralloc=i;
            }else{
                curralloc+=i;
            }
        }
        return student;
    }
    public static void main(String[] args) {
        int nums[]={10,20,30,40};
        int k=3;
        System.out.println(optimal(nums,k));
    }
}
