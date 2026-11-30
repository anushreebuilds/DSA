public class making_bouquets {
    public static int bruteforce(int bloomDay[],int m,int k){
    
        if(bloomDay.length<(m*k))
        return -1;

        int min=0;
        int max=0;
        for(int i=0;i<bloomDay.length;i++){
            max=Math.max(max,bloomDay[i]);
            min=Math.min(min,bloomDay[i]);
        }
        for(int i=min;i<=max;i++){
            if(possible(bloomDay,i,m,k)==1)
            return i;
        }
        return -1;
    }

    public static int optimal(int bloomDay[],int m,int k){
         if(bloomDay.length<(m*k))
        return -1;

        int min=bloomDay[0];
        int max=bloomDay[0];
        int ans=-1;
        for(int i=0;i<bloomDay.length;i++){
            max=Math.max(max,bloomDay[i]);
            min=Math.min(min,bloomDay[i]);
        }
       while(min<=max){
        int day=min+(max-min)/2;
        if(possible(bloomDay,day,m,k)==1){
            ans=day;
            max=day-1;
        }else{
            min=day+1;
        }
       }
       return ans;
    }

    public static int possible(int bloomDay[],int i,int m,int k){
        int count=0;
        int noOfBouquets=0;
        for(int j=0;j<bloomDay.length;j++){
            if(i>=bloomDay[j]){
                count++;
            }else{
                noOfBouquets=count/k;
                count=0;
            }
        }
        noOfBouquets=count/k;
        if(noOfBouquets >= m)
        return 1;
        else
        return 0;
    }

    public static void main(String[] args) {
        int bloomDay[]={7,7,7,7,12,7,7};
        int m = 2;
        int k = 3;

        System.out.println(bruteforce(bloomDay,m,k));
        System.out.println(optimal(bloomDay,m,k));
    }
}
