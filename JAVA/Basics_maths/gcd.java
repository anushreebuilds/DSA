package JAVA.Basics;

public class gcd {
    public static void main(String[] args) {
        int a=2;
        int b=4;
        bruteforce(a,b);
        optimal_euclides(a,b);
        System.out.println(lcm(a,b));
    }

    public static void bruteforce(int a,int b){
         int max=0;
         //for negative ----------We only care about the magnitude for GCD, not the sign.(GCD is always expressed as +ve)so
        // a=Math.abs(a);
        // b=Math.abs(b);
        //then the normal code works
        for(int i=1;i<=Math.min(a,b);i++){      //without i<"="max we would get output as 1 but ans is 2 ,cuz the value starts checking after the smallest num,not the small num
            if(a%i==0 && b%i==0)
                 max=Math.max(max,i);
        }System.out.println(max);
    }

    public static void optimal_euclides(int a,int b){
        while(b!=0){//if a is smaller the code automatically chnage a=bigger and b=smaller than a after first while loop 
            int reminder=a%b;//euclides---keep dividing untill one num=0 and the other gives gcd
            a=b;
            b=reminder;
        }
        System.out.println(a);//tc=o(log n)
    }

    public static int lcm(int a,int b){
        int max=Math.max(a,b);
        while(true){
            if(max%a==0 && max%b==0){
                return max;
            } max++;
        }
    }
}
