import java.util.HashMap;

public class romanToInteger {
    public static int switchApproach(String s) {
        int sum=0;
        for(int i=0;i<s.length();i++){
            int current=getValue(s.charAt(i));
            
            if(i+1<s.length()){
                int next=getValue(s.charAt(i+1));
                if(current>=next)
                sum+=current;
                else
                sum-=current;
            }
            else
            sum+=current;
        }
        return sum;
    }
    public static int getValue(char c){
        switch(c){
            case 'I':return 1; 
            case 'V':return 5;
            case 'X':return 10;
            case 'L':return 50;
            case 'C':return 100;
            case 'D':return 500;
            case 'M':return 1000;
        }
        return 0;
    }
     public static int hashmapApproach(String s) {
        HashMap<Character,Integer> romanValues=new HashMap<>();
        romanValues.put('I', 1);
        romanValues.put('V', 5);
        romanValues.put('X', 10);
        romanValues.put('L', 50);
        romanValues.put('C', 100);
        romanValues.put('D', 500);
        romanValues.put('M', 1000);
        int sum=0;
        for(int i=0;i<s.length();i++){
            int current=romanValues.get(s.charAt(i));
            
            if(i+1<s.length()){
                int next=romanValues.get(s.charAt(i+1));
                if(current>=next)
                sum+=current;
                else
                sum-=current;
            }
            else
            sum+=current;
        }
        return sum;
    }
    public static void main(String[] args) {
        String s="IVMCX";
        System.out.println(switchApproach(s));
        System.out.println(hashmapApproach(s));
    }
}
