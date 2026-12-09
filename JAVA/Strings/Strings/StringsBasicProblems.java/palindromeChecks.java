public class palindromeChecks {
    private static boolean alphaNumerical(char ch){
        return(ch>='A' && ch<='Z') || (ch>='a' && ch<='z') || (ch>='0' && ch<='9');
    }
    private static char lowerCase(char ch){
        if(ch>='A'&& ch<='Z'){      //ascii value of'A'=65
            return (char)(ch+32);//if ch='A'; 'A'+32=65+32=97 and to get in char we use (char)
        }
        return ch;
    }
    public static boolean bruteforce(String s){
         StringBuilder sb= new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(alphaNumerical(ch)){
                sb.append(lowerCase(ch));
            }
        }
        String ans=sb.toString();
        String reverse=sb.reverse().toString();

        return ans.equals(reverse);
    }
    public static boolean better(String s) {
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(alphaNumerical(ch)){
                sb.append(lowerCase(ch));
            }
        }
        int left=0;
        int right=sb.length()-1;
        while(left<right){
            if(sb.charAt(left)!=sb.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static boolean optimal(String s) {
    
        int left=0;
        int right=s.length()-1;
        while(left<right){
            while(left<right && !alphaNumerical(s.charAt(left))){
                left++;
            }
            while(left<right && !alphaNumerical(s.charAt(right))){
                right--;
            }
            if(lowerCase(s.charAt(left)) != lowerCase(s.charAt(right))){
                return false;
            }
            left++;
            right--;
        }   
        return true;
    }


    //using inbuilts
     public static boolean optimal1(String s) {
        int left=0;
        int right=s.length()-1;
        while(left<right){
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
             while(left <right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right))){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args) {
        String s= "A man, a plan, a canal: Panama";
        System.out.println(bruteforce(s));
        System.out.println(better(s));
        System.out.println(optimal(s));
        System.out.println(optimal1(s));
    }
}
