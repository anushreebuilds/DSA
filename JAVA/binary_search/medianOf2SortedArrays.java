public class medianOf2SortedArrays {
    public static double bruteforce(int nums1[],int nums2[]){
        int m=nums1.length;
        int n=nums2.length;
        int ans[]=new int[m+n];
        int i=0;
        int j=0;
        int k=0;
        while(i<m && j<n){
            if(nums1[i]<=nums2[j]){
            ans[k]=nums1[i];
            k++;
            i++;
            }else{
               ans[k]=nums2[j];
               k++;
                j++;
            }
        }
        while(i<m){
            ans[k]=nums1[i];
            k++;
            i++;
        }
        while(j<n){
           ans[k]=nums2[j];
           k++;
            j++;
        }
        int mid=ans.length/2;
        if(ans.length%2 ==1){
            return (double)ans[mid];
        }else{
           return ((double)(ans[mid]+ans[mid-1])/2);
        }
    }
    public static double better(int[] nums1, int[] nums2) {
        int m=nums1.length;
        int n=nums2.length;
      
        int i=0;
        int j=0;

        int previous=0;
        int current=0;

        int mid=(n+m)/2;
        for(int k=0;k<=mid;k++){
        previous=current;
        if(i<m && j<n){
            if(nums1[i]<=nums2[j]){
            current=nums1[i];
            i++;
            }
            else{
               current=nums2[j];
                j++;
            }
        }
        else if(i<m){
            current=nums1[i];
            i++;
        }
        else{
           current=nums2[j];
            j++;
        }
        }
       
        if((n+m)%2 ==1){
            return (double)current;
        }else{
           return ((double)(current+previous)/2);
        }
    }
     public static double optimal(int[] nums1, int[] nums2) {
        if(nums1.length>nums2.length){
            return optimal(nums2,nums1);
        }
        int n=nums1.length;
        int m=nums2.length;
        int left=0;
        int right=n;
        int size=(n+m+1)/2;
        while(left<=right){
            int mid1=left+(right-left)/2;
            int mid2=size-mid1;
            int l1=Integer.MIN_VALUE;
            int l2=Integer.MIN_VALUE;
            int r1=Integer.MAX_VALUE;
            int r2=Integer.MAX_VALUE;

            if(mid1<n)r1=nums1[mid1];
            if(mid2<m)r2=nums2[mid2];
            if(mid1-1>=0)l1=nums1[mid1-1];
            if(mid2-1>=0)l2=nums2[mid2-1];

            if(l1<=r2 && l2<=r1){
                if((n+m)%2 !=0){
                    return (double)Math.max(l1,l2);
                }else{
                    return (double)((Math.max(l1,l2))+(Math.min(r1,r2)))/2;
                }
            }else if(l1>r2) right=mid1-1;
            else left=mid1+1;
        }
        return 0.0;
    }
    public static void main(String[] args) {
        int nums1[]={1,2,3,4,5,8};
        int nums2[]={5,6,8,9};
        System.out.println(bruteforce(nums1,nums2));

        System.out.println(better(nums1,nums2));

        System.out.println(optimal(nums1,nums2));
    }
}
