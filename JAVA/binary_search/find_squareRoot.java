public class find_squareRoot {
    public static void bruteforce(int x){
        int ans=0;
        for(int i=1;i<=x;i++){
            if((long)i*i<=x)
                ans=i;
            else
                break;
        }
        System.out.println(ans);
    }

    public static int optimal(int x){
          int left=0;
        int right=x;
        while(left<=right){
            int mid=left+(right-left)/2;
            if((long)mid*mid<=x){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        return right;
    }
    public static void main(String[] args) {
        int x=1;
        bruteforce(x);

        System.out.println(optimal(x));
    }
}
