package JAVA.binary_Search_2d;

public class rowWithMax1s {
     public static int bruteforce(int[][] arr) {
               // code here
               int m=arr.length;
               int n=arr[0].length;

               int answer=-1;
               int max1s=0;
               for(int i=0;i<m;i++){
                   int count=0;
                   for(int j=0;j<n;j++){
                       if(arr[i][j]==1){
                           count++;
                       }
                   }
                   if(max1s<count){
                       max1s=count;
                       answer=i;
                   }
               }
               return answer;
           }

    public static int optimal(int[][] arr) {
     int rows=arr.length;
     int cols=arr[0].length;
     
     int maxcount=-1;
     int answer=-1;
     for(int i=0;i<rows;i++){
         int low=0;
         int high=cols-1;
         int first1=-1;
         
         while(low<=high){
             int mid=low+(high-low)/2;
             if(arr[i][mid]==1){
                 first1=mid;
                  high=mid-1;
             }else{
                 low=mid+1;
             }
         }
         if(first1==-1)
         continue;
         
         int count=cols-first1;
         if(count>maxcount){
             maxcount=count;
             answer=i;
         }
     }
     return answer;
    }

     public static int optimal2(int[][] arr) {
       int n=arr.length;
       int m=arr[0].length;
       
       int rows=0;
       int cols=m-1;
       int answer=-1;
       while(rows<n && cols>=0){
           if(arr[rows][cols]==1){
               answer=rows;
               cols--;
           }else{
               rows++;
           }
       }
       return answer;
    }

public static void main(String[] args) {
    int arr[][]={{0,0,0,1,1},{0,1,1,1,1},{0,0,0,0,1},{0,0,0,0,0},{0,0,0,1,1}};
        System.out.println(bruteforce(arr));
        System.out.println(optimal(arr));
        System.out.println(optimal2(arr));

    }
}
