public class rotateString {
    public static boolean bruteforce(String s, String goal) {
        if(s.length() !=goal.length())return false;
        for(int i=0;i<s.length();i++){
            String sub=s.substring(0,i);
            String rotated=s.substring(i).concat(sub);//OR s.substring(i)+s.substring(0,i);
            if(rotated.equals(goal))return true;
        }
        return false;
    }
    public static boolean optimal(String s, String goal) {
        if(s.length() != goal.length())return false;
        s=s.concat(s);
        return s.contains(goal);
    }
     
    public static void main(String[] args) {
        String s="troiuy";
        String goal="oiuytr";//remember rotation is not reversing
        System.out.println(bruteforce(s,goal));
        System.out.println(optimal(s,goal));
    }
}
