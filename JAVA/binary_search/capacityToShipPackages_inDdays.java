public class capacityToShipPackages_inDdays {
   
    public static int bruteforce(int[] weights, int day) {
        int min=weights[0];
        int max=0;
        for(int i:weights){
            max+=i;
            min=Math.max(min,i);
        }
        for(int i=min;i<=max;i++){
            if(days(weights,i)<=day){
                return i;
            }
        }
        return -1;
    }

    public static int optimal(int weights[],int days){
        int min=weights[0];
        int max=0;
        for(int i:weights){
            max+=i;
            min=Math.max(min,i);
        }
        if(days==weights.length){
            return min;
        }
        while(min<=max){
            int capacity=min+(max-min)/2;
            if(days(weights,capacity)<=days){
               max=capacity-1;
            }else{
                min=capacity+1;
            }
        }
        return min;
    }

    public static int days(int weights[],int capacity){
        int days=1;
        int load=0;
        for(int i:weights){
            load+=i;
            if(load>capacity){
                days++;
                load=i;
            }
        }
        return days;
    }

    public static void main(String[] args) {
        int weights[]={3,2,2,4,1,4};
        int day=3;
        System.out.println(bruteforce(weights,day));

        System.out.println(optimal(weights,day));
    }
}
