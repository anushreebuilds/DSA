package recursion_basics;

public class print_n_to_1 {
    public static void main(String[] args) {
        int n=6;
        recursion(n);
    }
    public static void recursion(int n){
        if(n==0)
            return;
        System.out.println(n);
        recursion(n-1);
    }
}
