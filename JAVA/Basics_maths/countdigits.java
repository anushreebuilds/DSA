package JAVA.Basics;


public class countdigits {
    public static void main(String[] args) {
        int n=12345;
        bruteforce(n);
        optimal(n);
    }
    public static void bruteforce(int n){
        int count=0;
        while(n>0){
            count++;
            n/=10;
        }
        System.out.println(count);
    }

    public static void optimal(int n){
        int count=(int)Math.log10(n)+1;
        System.out.println(count);
    }
}
