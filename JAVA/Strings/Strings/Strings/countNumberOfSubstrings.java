public class countNumberOfSubstrings {
    public static long bruteforce(String s) {
       long count=0;
       for(int i=0;i<s.length();i++){
        int freq[]=new int[10];
        for(int j=i;j<s.length();j++){
            freq[s.charAt(j)-'a']++;
            int odd=0;
            for(int k=0;k<10;k++){
                if(freq[k]%2 !=0)
                odd++;
            }
            if(odd<=1)count++;
        }
       }
       return count;
    }
    public static void main(String[] args) {
        String s="aabbjj";
        System.out.println(bruteforce(s));
    }
}
