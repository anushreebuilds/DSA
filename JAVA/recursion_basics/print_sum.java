package JAVA.recursion_basics;

public class print_sum {
    public static void main(String[] args) {
        int n=10;
        System.out.println(sum(n));
    }
    public static int sum(int n){
        if(n==1)
            return 1;       // or if (n==0) return 0;
        
        return n + sum(n-1);
    }
}
