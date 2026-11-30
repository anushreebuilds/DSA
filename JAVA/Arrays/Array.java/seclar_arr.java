import java.util.*;

public class seclar_arr {

    public static void bruteforce(int arr[]) {
        Arrays.sort(arr);
        System.out.println("largest :"+arr[arr.length-1]);
        System.out.println("second largest :"+arr[arr.length-2]);
      
    }
    public static void optimal(int arr[]){
        int lar=Integer.MIN_VALUE;
        int seclar=Integer.MAX_VALUE;
            for(int i=0;i<arr.length;i++){ 
                if(arr[i]>lar){         
                    seclar=lar;
                    lar=arr[i];
                }
                else if(arr[i]>seclar && arr[i]!=lar){
                    seclar=arr[i];
                }
            }
            System.out.println("largest :"+lar);
            System.out.println("second largest :"+seclar);
    }

    public static void followup(int arr[]){     //find sec lar without Integer.MIN-VALUE,withour sorting and in one traversal
        if(arr.length<2)return;
        int lar=arr[0];
        int seclar=arr[1];
        lar=Math.max(arr[0],arr[1]);
        seclar=Math.min(arr[0],arr[1]);
        for(int i=2;i<arr.length;i++){
            if(lar<arr[i]){
                seclar=lar;
                lar=arr[i];
            }else if(seclar<arr[i] && arr[i]!=lar)
                seclar=arr[i];
        }
        System.out.println(lar);
        System.out.println(seclar);
    }

    public static void main(String[] args) {
        int arr[]={3,6,2,4,6,8,9,12};
        int arr1[]={3,6,2,4,6,8,9,12};
        bruteforce(arr);
        optimal(arr1);
        followup(arr1);
        //find for secsmall and small
    }
}
