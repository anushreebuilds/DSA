public class painters_partition {
    public static int optimal(int A, int[] C) {
        long min=0;
        long max=0;
        for(int i:C){
            min=Math.max(min,i);
            max+=i;
        }
        while(min<=max){
            long time=min+(max-min)/2;
            if(painters(C,time)<=A){
                max=time-1;
            }else{
                min=time+1;
            }
        }
        return (int)min;
    }
    public static int painters(int C[],long time){
        int painter=1;
        long currtime=0;
        for(int i:C){
            if(currtime+i>time){
                painter++;
                currtime=i;
            }else{
                currtime+=i;
            }
        }
        return painter;
    }
    public static void main(String[] args) {
        int C[]={1, 8, 11, 3};
        int A=2 ;
        System.out.println(optimal(A,C));
    }
}
