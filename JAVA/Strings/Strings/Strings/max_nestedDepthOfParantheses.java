public class max_nestedDepthOfParantheses {
     public static int optimal(String s) {
        int count=0;
        int max=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                count++;
                max=Math.max(count,max);
            }else if(s.charAt(i)==')'){
                count--;
            }else
            continue;
        }
        return max;
    }
     public static int bruteforce(String s) {
        int max=0;
       for(int i=0;i<s.length();i++){
        int count=0;
        for(int j=0;j<=i;j++){
            if(s.charAt(j)=='('){
                count++;
            }else if(s.charAt(j)==')'){
                count--;
            }
        }
        max=Math.max(count,max);
       }
       return max;
    }
    public static void main(String[] args) {
        String s="((())())())";
        System.out.println(bruteforce(s));
        System.out.println(optimal(s));
    }
}
