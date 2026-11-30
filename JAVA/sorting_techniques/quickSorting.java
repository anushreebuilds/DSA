package sorting_techniques;

public class quickSorting {
    public static void main(String[] args) {
        int arr[]={5,3,2,1,9,5,4,6};
        divide(arr,0,arr.length-1);

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void divide(int arr[],int low,int high){
        if(low>=high){
            return;
        }
        int pivot= partition(arr,low,high);
        divide(arr,low,pivot-1);
        divide(arr,pivot+1,high);
    }
    public static int partition(int arr[],int low,int high){
        int pivot=arr[high];
        int i=low-1;
        for(int j=low;j<high;j++){
            if(arr[j]<pivot){
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        i++;
        int temp=arr[high];
        arr[high]=arr[i];
        arr[i]=temp;

        return i;
    }
}
