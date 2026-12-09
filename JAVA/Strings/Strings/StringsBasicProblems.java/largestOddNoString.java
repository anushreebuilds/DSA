public class largestOddNoString {
     public static  String bruteforce(String num) {
        String ans="";
        for(int i=0;i<num.length();i++){
            for(int j=i;j<num.length();j++){
                String sub= num.substring(i,j+1);
                int last=sub.charAt(sub.length()-1);
                if(last%2 !=0 && sub.length()>ans.length()){
                    ans=sub;
                }
            }
        }
            return ans;
        }
    public static String optimal(String num) {
        String ans="";
        for(int i=num.length()-1;i>=0;i--){
           int last=num.charAt(i)-'0';
           if(last%2 !=0)
           return num.substring(0,i+1);
        }
            return ans;
        }
    public static void main(String[] args) {
        String ans= "58640";
        System.out.println(bruteforce(ans));
        System.out.println(optimal(ans));
    }
}
