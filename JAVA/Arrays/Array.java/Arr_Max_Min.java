import java.util.*;
public class Arr_Max_Min {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("size");
        int size=sc.nextInt();

        int arr[]= new int[size];

        System.out.println("elements");
        int max=Integer.MIN_VALUE;
        int min= Integer.MAX_VALUE;
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
             if(max<arr[i]){
                max=arr[i];
            }
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println("max ele="+max);
        System.out.println("min ele="+min);

    }
    
}
