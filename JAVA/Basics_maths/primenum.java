package JAVA.Basics;

public class primenum {
    public static void main(String[] args) {
        int num=11;
       System.out.println(bruteforce(num)); 
       System.out.println();
       System.out.println(optimal(num));
    }
    public static boolean bruteforce(int num){
        int count=0;
        for(int i=1;i<=num;i++){
            if(num%i==0)
                count++;
        }
        return count==2;
    }
    public static boolean optimal(int num){
        int count=0;
        for(int i=1;i<=Math.sqrt(num);i++){
            if(num%i==0){
                count++;                //-------------understand why inner if is inside outer if----------------
            if(num/i !=i)count++;
            }
        }
        return count==2;
    }
}
