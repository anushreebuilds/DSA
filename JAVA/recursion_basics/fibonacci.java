package JAVA.recursion_basics;

public class fibonacci {
    public static void main(String[] args) {
        int n=7;
        System.out.println(optimal_recursion(n));
        better(n);
        System.out.println();
        bruteforce(n);

    }
    public static int optimal_recursion(int n){
        if(n<=1)return n;
        return optimal_recursion(n-1)+optimal_recursion(n-2);
    }
    public static void better(int n){
        if(n==0)
            System.out.println("nth : "+ n);
        else if(n==1)
            System.out.println("nth :"+n);
        else{
            System.out.print("nth :");
            System.out.print("0"+" ");
            System.out.print("1"+" ");
            int a=0;
            int b=1;
            for(int i=2;i<=n;i++){
                int c=a+b;
                a=b;
                b=c;
                System.out.print(c+" ");
            }
        }
    }

    public static void bruteforce(int n){
        if(n==0) System.out.println("nth :"+n);
        else if(n==1) System.out.println("nth :"+n);
        else  {
            int fib[]= new int[n+1];
             fib[0] = 0;
             fib[1] = 1;

            for(int i=2;i<=n;i++){
                fib[i]=fib[i-1]+fib[i-2];
            }
            System.out.print("nth :");
            System.out.print("0 1"+" ");
            for(int i=2;i<=n;i++){
                System.out.print(fib[i]+" ");
            }

        }
    }
}
