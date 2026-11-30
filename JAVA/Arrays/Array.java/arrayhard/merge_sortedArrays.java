package arrayhard;


public class merge_sortedArrays{
    public static void bruteforce(int nums1[],int nums2[],int m,int n){
        for(int j =0;j<n;j++){
            boolean found=false;
            for(int i=0;i<m;i++){
                if (nums1[i]>=nums2[j]) {
                    for(int k=nums1.length-1;k>i;k--){
                        nums1[k]=nums1[k-1];
                    }
                    nums1[i]=nums2[j];
                    m++;
                    found=true;
                    break;

                }
            }
            if(!found){
                nums1[m]=nums2[j];
                m++;
            }
        }
    }

     public static void optimal(int[] nums1, int m, int[] nums2, int n) {
      int i=m-1;
      int j=n-1;
      int k=nums1.length-1;
      while(i>=0 && j>=0){
        if(nums1[i]>=nums2[j]){
            nums1[k]=nums1[i];
            i--;k--;
        }else{
            nums1[k]=nums2[j];
            k--;j--;
        }
      }
      while(j>=0){
        nums1[k]=nums2[j];
        j--;k--;
      }
      }

    public static void main(String[] args) {
        int nums1[]={2,7,0,0,0};
        int nums2[]={1,8,10};
        int m=2;
        int n=3;
        bruteforce(nums1,nums2,m,n);
        for(int i=0;i<nums1.length;i++){
            System.out.print(nums1[i]+",");
        }

        System.out.println();

        int arr1[]={2,5,7,0,0,0};
        int arr2[]={1,3,8};
        int x=3;
        int y=3;
        optimal(arr1,x,arr2,y);
        for(int i=0;i<nums1.length;i++){
            System.out.print(arr1[i]+",");
        }
       
    }

}