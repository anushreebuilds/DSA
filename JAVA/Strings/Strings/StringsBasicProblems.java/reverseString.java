public class reverseString {
    //bruteforce---->copy the original array to new char arr then replace original arr by traversing backward in new array
     public static void optimal(char[] s) {
        int left=0;
        int right=s.length-1;
        while(left<right){
            char temp=s[left];
            s[left]=s[right];
            s[right]=temp;
            right--;
            left++;
        }
        System.out.println(s);
    }
    public static void main(String[] args) {
        char s[]={'d','e','t','a'};
        optimal(s);
    }
}
