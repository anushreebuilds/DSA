import java.util.*;
public class longestCommonPrefix {
     public static String bruteforce(String[] strs) {
        String ans="";
        for(int i=1;i<=strs[0].length();i++){
            String prefix=strs[0].substring(0,i);
            boolean match=true;
            for(int j=0;j<strs.length;j++){
                if(!strs[j].startsWith(prefix)){
                    match =false;
                    break;
                }
            }
                if(match){
                    ans=prefix;
                 }
                    else{
                    break;
                }
        }return ans;
    }
     public static String strivers(String[] strs) {
       if(strs.length==0)
       return "";
       Arrays.sort(strs);
       String first=strs[0];
       String last=strs[strs.length-1];
       int length=0;
       while(length<first.length() && length<last.length() && first.charAt(length)==last.charAt(length)){
        length++;
       }
       return first.substring(0,length);
    }
    public static void main(String[] args) {
        String arr[]={"apple","approach","app"};
        System.out.println(bruteforce(arr));
        System.out.println(strivers(arr));
    }
}
