package JAVA.Basics;

public class amrstrong {
    public static void main(String[] args) {
        int n=153;
        onlyapproach(n);
    }
    public static void onlyapproach(int n){
        if(n<0)return ;

        int count=0;
        int num=n;//save the original
        while(n>0){
            count++;
            n=n/10;
        }
        n=num;
        int sum=0;
        while(n>0){
            int lastdig=n%10;
            sum+=Math.pow(lastdig,count);
            // int pow=1;
            // for(int i=0;i<count;i++){
            //     pow=pow*lastdig;
            // }sum+=pow;
            n=n/10;
        }
        if(sum==num)
            System.out.println("yes");
        else
            System.out.println("no");
    }
}
//tc=o(log n)//no.of dig