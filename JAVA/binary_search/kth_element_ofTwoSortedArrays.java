public class kth_element_ofTwoSortedArrays {
     public static int better(int a[], int b[], int k) {
        int i=0;
        int j=0;
        int n=a.length;
        int m=b.length;
        int ans=-1;
       while(k>0){
           if(i<n && j<m){
               if(a[i]>=b[j]){
                   ans=b[j];
                   j++;
               }else{
                   ans=a[i];
                   i++;
               }
           }
           else if(i<n){
               ans=a[i];
               i++;
           }
           else{
               ans=b[j];
               j++;
           }
           k--;
       }
       return ans;
        
    }
    public static int optimal(int a[],int b[],int k){
         int n1=a.length;
        int n2=b.length;
        if(n1>n2){
            return optimal(b,a,k);
        }
        int low=Math.max(0,k-n2);
        int high=Math.min(n1,k);
        while(low<=high){
            int mid1=low+(high-low)/2;
            int mid2=k-mid1;
            
            int l1=Integer.MIN_VALUE;
            int l2=Integer.MIN_VALUE;
            int r1=Integer.MAX_VALUE;
            int r2=Integer.MAX_VALUE;
            
            if(mid1<n1)r1=a[mid1];
            if(mid2<n2)r2=b[mid2];
            if(mid1-1>=0)l1=a[mid1-1];
            if(mid2-1>=0)l2=b[mid2-1];
            
            if(l1<=r2 && l2<=r1){
                return Math.max(l1,l2);
            }
            else if(l1>r2){
                high=mid1-1;
            }
            else low=mid1+1;
        }
        return 0;
    }
    
    public static void main(String[] args) {
        int a[]={1,2,5,9};
        int b[]={3,5,8,9};
        int k=3;
        System.out.println(better(a,b,k));
        System.out.println(optimal(a,b,k));
    }
}
