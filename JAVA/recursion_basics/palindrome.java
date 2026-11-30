package JAVA.recursion_basics;

public class palindrome {
    public static void main(String[] args) {
        String s="i am nan ma i";
        boolean ans=bruteforce(s);
        if(ans)
            System.out.println("palindrome");
        else
            System.out.println("not an palindrome");

        System.out.println(recursion(0,s));

    }
    public static boolean bruteforce(String s){
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(!Character.isLetterOrDigit(s.charAt(left)))
                left++;
            else if(!Character.isLetterOrDigit(s.charAt(right)))
                right--;
            else if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
                return false;
            }
            else {
                left++;
                right--;
            }
        }
        return true;
    }

    public static boolean recursion(int i,String s){
        if(s.length()/2 <=i)
            return true;
        if(s.charAt(i) != s.charAt(s.length()-1-i))
            return false;
        return recursion(i+1,s);
    }
}
