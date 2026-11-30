package JAVA.Basics;

public class reverse {
    public static void onlyapproach(int n){
        int rev=0;
        while(n>0){
            int lastdig=n%10;
            rev=rev*10+lastdig;
            n=n/10;
        }
        System.out.println(rev);
    }
    
    public static void main(String[] args) {
        int n=123435;
        onlyapproach(n);
    }
}
