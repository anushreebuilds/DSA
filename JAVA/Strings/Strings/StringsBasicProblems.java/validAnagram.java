import java.util.Arrays;

public class validAnagram {
     public  static boolean bruteforce(String s, String t) {
        if(s.length() != t.length())return false;
        char As[]=s.toCharArray();
        char At[]=t.toCharArray();
        Arrays.sort(As);
        Arrays.sort(At);
        return Arrays.equals(As,At);
    }
    public static boolean optimal(String s, String t) {
        if(s.length() != t.length())return false;
       int freq[]=new int[26];
       for(int i=0;i<s.length();i++){
        freq[s.charAt(i)-'a']++;
        freq[t.charAt(i)-'a']--;//freq can be -ve / 0 / +ve
       }
       for(int count:freq){
        if(count !=0)return false;
       }
       return true;
    }
    public static void main(String[] args) {
        String s="anushree";
        String t="eruseahn";
        System.out.println(bruteforce(s,t));
        System.out.println(optimal(s,t));
    }
}
