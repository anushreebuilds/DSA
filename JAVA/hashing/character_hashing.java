package JAVA.hashing;

public class character_hashing {
    public static void main(String[] args) {
        String s= "asdfgss";
        char find='s';
        lowercase(s,find);

        String x="SSDS";
        char check= 'S';
        uppercase(x,check);

        String k="Aa15552@";
        ascii_characters_all(k);

    }
    public static void lowercase(String s,char find){
        int hash[]= new int[26];//total alphabets size
        for(int i=0;i<s.length();i++){
            hash[s.charAt(i)-'a']++;
        }
        System.out.println(hash[find-'a']);
    }
                //same as lowercase 
    public static void uppercase(String x,char check){
        int hash[]= new int[26];//total alphabets size
        for(int i=0;i<x.length();i++){
            hash[x.charAt(i)-'A']++;
        }
        System.out.println(hash[check-'A']);
    }

     public static void ascii_characters_all(String k){
        int hash[]= new int[256];//total alphabets size
        for(int i=0;i<k.length();i++){
            hash[k.charAt(i)]++;        //the ASCII values of characters fit directly into these indexes.
                                        //so we dont subtract with 'a' or 'A'
        }
       for(int i=0;i<k.length();i++){
        System.out.println(k.charAt(i) + " -> " + hash[k.charAt(i)]);
       }
    }

    
}
