package recursion_basics;

public class print_1_to_n {
    public static void main(String[] args) {
        int n=10;
        recursion(n);
    }
    public static void recursion(int n){
        if(n==0)
            return;
        recursion(n-1);
        System.out.println(n);
    }
}
