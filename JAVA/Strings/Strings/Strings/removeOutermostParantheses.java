public class removeOutermostParantheses{
      public static String optimal(String s) {
        int count=0;
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                if(count>0){
                    sb.append('(');
                }
                count++;
            }
            else{
                count--;
                if(count>0){
                    sb.append(')');
                }
            }
        }
        return sb.toString();
    }
    public static String bruteforce(String s) {
        int count=0;
        int start=0;
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                count++;
            }
            else{
             count--;
            }
            if(count==0){
                sb.append(s.substring(start+1,i));
                start=i+1;
                }
            }
             return sb.toString();
    }
    public static void main(String[] args) {
        String s="(()(()))";
        System.out.println(bruteforce(s));
        System.out.println(optimal(s));
    }
}