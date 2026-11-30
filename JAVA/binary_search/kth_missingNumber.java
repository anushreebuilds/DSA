import java.util.HashSet;
import java.util.Set;
public static int bruteforce(int arr[],int k){
    int count=0;
    int num=1;
    
    while(true){
    boolean found=false;
    for(int i:arr){
        if(i==num){
            found=true;
            break;
        }
    }
    if(!found){
        count++;
        if(count==k)
            return num;
        }
        num++;
    }
}
public static int linear_scan(int arr[],int k){
      for(int i=0;i<arr.length;i++){
        if(arr[i]<=k)k++;
        else break;
       }
         return k;
}

    public static int using_Set(int arr[],int k){
         Set<Integer> set= new HashSet<>();
        for(int i:arr){
            set.add(i);
        }
         int noOfmissing=0;
        for(int i=1;i<=arr[arr.length-1];i++){
            if(!set.contains(i)){
                noOfmissing++;

            if(noOfmissing==k){
                return i;
            }
        }
     }
         return arr[arr.length-1]+(k-noOfmissing);
    }
    public static void main(String[] args) {
        int arr[]={2,3,5,6,9};
        int k=4;
        System.out.println(bruteforce(arr,k));
        System.out.println(linear_scan(arr,k));
        System.out.println(using_Set(arr,k));
    }

