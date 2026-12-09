import java.util.Collections;
import java.util.HashMap;
public class isomorphicStrings {
    public static boolean bruteforce(String s, String t) {
        if(s.length() != t.length())
        return false;
        for(int i=0;i<s.length();i++){
            for(int j=0;j<i;j++){
                if(s.charAt(i)==s.charAt(j) && t.charAt(i)!=t.charAt(j))return false;
                if(t.charAt(i)==t.charAt(j) && s.charAt(i) != s.charAt(j))return false;
            }
        }
        return true;
    }
    public static boolean optimal(String s,String t){
        if(s.length() != t.length())
            return false;
        HashMap<Character,Character> map1= new HashMap<>();
        HashMap<Character,Character> map2= new HashMap<>();
         for(int i=0;i<s.length();i++){
            if(map1.containsKey(s.charAt(i)) && map1.get(s.charAt(i)) != t.charAt(i))
                return false;
            if(map2.containsKey(t.charAt(i)) && map2.get(t.charAt(i)) != s.charAt(i))
                return false;
            map1.put(s.charAt(i),t.charAt(i));
            map2.put(t.charAt(i),s.charAt(i));

         }
         return true;
    }
    public static void main(String[] args) {
        String s="ab";
        String t="cc";
        System.out.println(bruteforce(s,t));
        System.out.println(optimal(s,t));
    }
}
