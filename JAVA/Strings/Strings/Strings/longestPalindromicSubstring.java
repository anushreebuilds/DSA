public class longestPalindromicSubstring {
     public static String bruteforce(String s) {
        String longest="";
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String sub=s.substring(i,j+1);
                if(isPalindromic(sub)){
                    if(sub.length()>longest.length())
                    longest=sub;
                }
            }
        }
         return longest;
    }
    private static boolean isPalindromic(String s){
        int left=0;
        int right=s.length()-1;
        while(left<=right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }left++;
            right--;
        }
        return true;
    }
    public static String optimal(String s) {
        String longest="";
        for(int i=0;i<s.length();i++){
            String odd= expand(s,i,i);
            String even=expand(s,i,i+1);
            if(odd.length()>longest.length()){
                longest=odd;
            }
            if(even.length()>longest.length()){
                longest=even;
            }
        }
        return longest;
    }
    private static String expand(String s,int left,int right){
        while(0<=left && right<s.length() && s.charAt(left)==s.charAt(right)){
            left--;
            right++;
        }
        return s.substring(left+1,right);
    }
    public static void main(String[] args) {
        String s="baab";//even length has 2 centre characters
        String s1="aaahaaa";//odd length has single centre character
        System.out.println(bruteforce(s));
        System.out.println(optimal(s1));
    }
}
