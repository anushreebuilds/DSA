public class rearrange_elements {
    public static void bruteforce(int nums[]){
        int pos=0;
        int neg=0;
        
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                pos++;
            }else neg++;
        }

        int p[]= new int[pos];
        int n[]= new int[neg];

        int pindex=0;
        int nindex=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                p[pindex]=nums[i];
                 pindex++;
            }else{
                n[nindex]=nums[i];
                nindex++;
            }
        }

        int ans[]= new int[nums.length];

        int ppointer=0;
        int npointer=0;
        for(int i=0;i<nums.length;i++){

            if(i%2==0){
                ans[i]=p[ppointer];
                ppointer++;
                
            }else{
                ans[i]=n[npointer];
                npointer++;
            }
        }
        
            for(int i=0;i<ans.length;i++){
                System.out.print(ans[i]+" ");
            }
    }

    public static void optimal(int nums[]){
         int pos=0;
        int neg=1;

        int ans[]= new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                ans[pos]=nums[i];
                pos=pos+2;
            }else{
                ans[neg]=nums[i];
                neg=neg+2;
            }
        }
       for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
       } 
    } 
    public static void main(String[] args) {
        int nums[]={-3,3,1,-8,3,-7};
        bruteforce(nums);
        System.out.println();
        optimal(nums);
    }
}
