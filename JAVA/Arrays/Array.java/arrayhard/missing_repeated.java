package arrayhard;

import java.util.HashMap;

public class missing_repeated{
    public static int[] bruteforce(int nums[]){
        int repeated=Integer.MIN_VALUE;
        int missing=Integer.MIN_VALUE;
        for(int i=1;i<=nums.length;i++){
            int count=0;
             for(int j=0;j<nums.length;j++){
                if(i==nums[j]){
                    count++;
                }
            }
             if(count==0)missing=i;
                 else if(count==2)repeated=i;
             }
        return new int[]{missing,repeated};

    }

    public static int[] better(int nums[]){                   
      int freq[]= new int[nums.length+1];       

      for(int i=0;i<nums.length;i++){             //  0 1 2 3 4 5 6       if n=5 
        freq[nums[i]]++;          //creats -> freqy = 0 1 1 1 1 0 2       if repeated=6 and missing=5
      }
      int missing=Integer.MIN_VALUE;
      int repeated=Integer.MIN_VALUE;
      for(int i=1;i<=nums.length;i++){
        if(freq[i]==0)missing=i;
        else if(freq[i]==2)repeated=i;
      }
       return new int[]{repeated,missing};
    }


    public static int[] betterHashMap(int[] nums) {

    int n = nums.length;

    HashMap<Integer, Integer> map = new HashMap<>();

    // Count
    for (int i = 0; i < n; i++) {
        map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
    }

    int missing = -1;
    int repeating = -1;

    // Check 1 to N
    for (int i = 1; i <= n; i++) {


        if (map.getOrDefault(i, 0) == 0)//java says i dont even exists in my map so take it as default 0,now we know i is the missing num
            missing = i;

        else if (map.getOrDefault(i, 0) == 2)
            repeating = i;
    }

    return new int[]{missing, repeating};
}

public static long[] optimal1(int nums[]){
    long s=0;//sum of elements in array
    long sn=0;//sum of 1 to n natural nums
    long s2=0;//squares of sum of elements in array
    long s2n=0;//square sum of 1 to n natural nums
    long n=nums.length;
    for(int i=0;i<n;i++){
        s+=(long)nums[i];
        s2+=(long)nums[i]*nums[i];
    }
    sn=(n*(n+1))/2;
    s2n=(n*(n+1)*(2*n+1))/6;
    long val1=s-sn;
    long val2=s2-s2n;
    val2=val2/val1;

    long repeated=(val1 + val2)/2;
    long missing=(repeated-val1);

    return new long[]{repeated,missing};

}


public static int[] optimal2(int nums[]){
    int n=nums.length;
    int xor=0;
    for(int i=0;i<n;i++){
        xor^=nums[i];
        xor^=(i+1);
    }
    int bit= (xor & -(xor-1));

    int candidate1=0;
    int candidate2=0;

    for(int i=0;i<n;i++){
        if((nums[i] & bit)!=0){
            candidate1^=nums[i];
        }else{
             candidate2^=nums[i];
        }
    }

    for(int i=1;i<=n;i++){
        if((i & bit)!=0){
            candidate1^=i;
        }else{
             candidate2^=i;
        }
    }

    int count=0;
    for(int i=0;i<n;i++){
        if(nums[i]==candidate1)count++;
    }

    if(count==2){
        return new int[]{candidate1,candidate2};
    }else{
        return new int[]{candidate2,candidate1};
    }

}

    public static void main(String[] args) {
        int nums[]={3,6,1,2,4,6};

        int result[]=bruteforce(nums);
        System.out.println("missing nums and repeated nums are : {"+result[0]+","+result[1]+"}");

        int answer[]=better(nums);
        System.out.println("repeated and missing : {"+answer[0]+","+answer[1]+"}");

        int ans[]=betterHashMap(nums);
        System.out.println("repeated and missing : "+ans[0]+" "+ans[1]);

        long res[]=optimal1(nums);
        System.out.println("repeated = "+res[0]+" "+"missing = "+res[1]);

        int solution[]=optimal2(nums);
        System.out.println("repeated = "+ solution[0]+" missing = "+solution[1]);
    }
}