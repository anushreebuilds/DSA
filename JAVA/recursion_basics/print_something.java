package recursion_basics;

public class print_something {
    public static void main(String[] args) {
        int n=10;
        String name ="Anushree";
        recursion(n,name);
    }

    public static void recursion(int n,String name){
        if(n==0)
            return;

        recursion(n-1,name);
        System.out.println(name);
    }
}
