package JAVA.hashing;

public class number_hashing {
    public static void main(String[] args) {
        int arr[]={1,4,2,1,3,1};
        int find=1;
        System.out.println(hashing(arr,find));
    }
    public static int hashing(int arr[],int find){
        int hash[]=new int[arr.length+1];
        for(int i=0;i<arr.length;i++){
            hash[arr[i]]++;
        }
       
            return hash[find];
    }
}
