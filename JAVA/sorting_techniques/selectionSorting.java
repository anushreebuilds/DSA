package sorting_techniques;

public class selectionSorting {
   public static void main(String[] args) {
    int arr[]={5,4,4,3,1,2};
    selectionsort(arr);
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }
    System.out.println();
    int arr1[]={3,6,2,12,3};
    select(arr1,0);
    for(int i=0;i<arr1.length;i++){
        System.out.print(arr1[i]+" ");
    }
   }
   public static void selectionsort(int arr[]){
    for(int i=0;i<arr.length-1;i++){
        int mindex=i;
        for(int j=i+1;j<arr.length;j++){
            if(arr[j]<arr[mindex]){
                mindex=j;
            }
        }
         int temp=arr[mindex];
            arr[mindex]=arr[i];
            arr[i]=temp;
        }
    }

    public static void select(int arr1[],int n){
        if(n==arr1.length-1)return;
        int mindex=n;
        for(int i=n+1;i<arr1.length;i++){
            if(arr1[mindex]>arr1[i]){
               mindex=i;
            }
        }
         int temp=arr1[mindex];
            arr1[mindex]=arr1[n];
            arr1[n]=temp;

            select(arr1,n+1);
    }
}

