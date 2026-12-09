public class stringToInteger {
        public static int optimal(String s) {
        int i=0;
        long result=0;
        while(i<s.length() && s.charAt(i)==' '){
            i++;
        }
        int sign=1;
        if(i<s.length() && s.charAt(i)=='-'){
            sign=-1;
            i++;
        }else if(i<s.length() && s.charAt(i)=='+'){
            i++;
        }
        
        while(i<s.length() && s.charAt(i)<='9' && s.charAt(i)>='0'){
            int digit=s.charAt(i)-'0';
            result=result*10+digit;
            i++;

            long signedValue=result*sign;
            if(signedValue>Integer.MAX_VALUE)
            return Integer.MAX_VALUE;
            if(signedValue<Integer.MIN_VALUE)
            return Integer.MIN_VALUE;
        }
        return (int)result*sign;
    }
    public static void main(String[] args) {
        String s="  -4503.2";//rememeber how 0 is dissolved in String = " -076"//gives -76
        System.out.println(optimal(s));
    }
}
