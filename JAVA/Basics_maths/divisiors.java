package JAVA.Basics;

public class divisiors {
    public static void main(String[] args) {
        int n=12;
        bruteforce(n);
        System.out.println();
        optimal(n);
    }

    public static void bruteforce(int n){//prints all divisors
       for(int i=1;i<=n;i++){
        if(n%i==0)
            System.out.println(i);
       }
    }
    public static void optimal(int n){//count all divisors of a n
         int count=0;
        for(int i=1;i<=Math.sqrt(n);i++){       //i goes till sqrt(n)i.e-sqrt(12)=3.454... so i<=3
            if(n%i==0){
                count++;
             System.out.println(i);
            if(n/i != i)count++;   //if the num is already present then dont add 
            System.out.println(n/i);//understand why inner if is inside outer if
            }
                        
        }
        System.out.println();
       System.out.println(count);
    }
}
