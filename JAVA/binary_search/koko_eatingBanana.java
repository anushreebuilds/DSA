public class koko_eatingBanana {
    public static int bruteforce(int piles[],int h){
    
        int max=0;
        for(int i=0;i<piles.length;i++){
            max=Math.max(piles[i],max);
        }
        for(int i=1;i<=max;i++){
            long sum=0;
            for(int j=0;j<piles.length;j++){
                sum+=Math.ceil((double)piles[j]/i);
            }
            if(sum<=h){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int piles[]={3,4,5,6,7,2};
        int h=2;
        System.out.println(bruteforce(piles,h));
    }
}
