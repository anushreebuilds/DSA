package JAVA.recursion_basics;

public class facorial {
    public static void main(String[] args) {
        long n=4;
        System.out.println(fact(n));
    }
    public static long fact(long n){
        if(n==1)
            return 1;
        return n*fact(n-1);
    }

}
