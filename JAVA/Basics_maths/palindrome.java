package JAVA.Basics;

public class palindrome {
    public static void main(String[] args) {
        int n=121;
       System.out.println( onlyapproach(n));
    }
    public static boolean onlyapproach(int n){
        int rev=0;
        int num=n;//save n
        while(n>0){     //not n !=0 cuz its to check palindrome not reverse
            int lastdig=n%10;
            rev=rev*10+lastdig;
            n/=10;
        }
        return num==rev;
    }
}
