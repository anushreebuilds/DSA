import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class sortCharacterByFrequency {
    public static String bruteforce(String s) {
        HashMap<Character,Integer> map= new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        Character ch[]= new Character[s.length()];//why not char[]?? ---cuz using Charcter[] we can directly use custom comparator with Arrays.sort()
        for(int i=0;i<s.length();i++){
            ch[i]=s.charAt(i);
        }
            Arrays.sort(ch, (a,b) ->{
                int freqcount=Integer.compare(map.get(b),map.get(a));//b first cuz we need in descending order
                if(freqcount!=0)return freqcount;//mean both has same freq so compare lexicographically
                return Character.compare(a,b);//this is lexicographical comparision
            }//here we are returning answer to Array.sort not as output
            );
            StringBuilder sb= new StringBuilder();
            for(char i:ch){
                sb.append(i);
            }
            return sb.toString();
    }
    public static String usingHashArray(String s) {
        int freq[] =new int[128];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)]++;
        }
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<s.length();i++){
            int index=-1;
            int max=0;
            for(int j=0;j<128;j++){
                if(max<freq[j]){
                    max=freq[j];
                    index=j;
                }
            }
            if(index==-1)break;
            for(int k=0;k<max;k++){
                sb.append((char)index);
            }
            freq[index]=0;
        }
        return sb.toString();
    }
    public static String optimal(String s) {
        HashMap<Character,Integer> map=new HashMap<>();//to store char-freq
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        List<Character>[] bucket= new ArrayList[s.length()+1];//to store char into bucket grouped by there freq
        for(char c:map.keySet()){//keySet gives unique char from set
            int freq=map.get(c);
            if(bucket[freq]==null){//if null its new so create a arraylist to store all the characters
                bucket[freq]=new ArrayList<>();
            }
            bucket[freq].add(c);
        }
        StringBuilder sb= new StringBuilder();
        for(int i=bucket.length-1;i>=0;i--){//traverse back to get highest freq characters first
            if(bucket[i]!=null){
                for(char c:bucket[i]){//get all the characters from particular bucket
                    for(int j=0;j<i;j++){//append the char no.of times it occured i=no.of times they occured,i-j times they appeared
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        String s="uywyyyywuuw";
        System.out.println(bruteforce(s));
        System.out.println(usingHashArray(s));
        System.out.println(optimal(s));
    }
}
//for bruteforce
// Time Complexity (TC)
// Operation	Complexity
// Build frequency map	O(N)
// Create character array	O(N)
// Sort character array	O(N log N)
// Build result using StringBuilder	O(N)

// Overall TC: O(N log N)
// Space Complexity (SC)
// Data structure	Complexity
// HashMap	O(K), K = distinct characters
// Character array	O(N)
// StringBuilder	O(N)
// Sorting stack	O(N) worst case

// Overall SC: O(N)