package arrayhard;
import java.util.*;

public class merge_intervals {

    public static List<List<Integer>> bruteforce(int nums[][]) {

        Arrays.sort(nums, (a, b) -> Integer.compare(a[0], b[0]));

        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int start = nums[i][0];
            int end = nums[i][1];
            if(!ans.isEmpty() && end <= ans.get(ans.size()-1).get(1)){
                continue;
            }
            for(int j=i+1;j<nums.length;j++){
                if(end>=nums[j][0]){
                    end=Math.max(end,nums[j][1]);
                }
                else
                    break;
            }
            ans.add(new ArrayList<>(Arrays.asList(start,end)));
        
        }
            return ans;
      
    }


     public static void optimal(int[][] intervals) {
    Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));

    List<int[]> ans = new ArrayList<>();
    for(int i=0;i<intervals.length;i++){
        if(ans.isEmpty() || ans.get(ans.size()-1)[1]<intervals[i][0]){
            ans.add(new int []{intervals[i][0],intervals[i][1]});
        }else{
            int end=Math.max(intervals[i][1],ans.get(ans.size()-1)[1]);
              ans.get(ans.size()-1)[1]=end;
        }
      
    }
 // print answer
    for (int[] interval : ans) {
        System.out.println(Arrays.toString(interval));
    }
    }

    public static void main(String[] args) {

        int arr[][] = {{1,4},{2,7},{8,9},{3,9}};

        List<List<Integer>> answer = bruteforce(arr);

        for (int i = 0; i < answer.size(); i++) {
            System.out.println(answer.get(i));
        }

        System.out.println();

        optimal(arr);
    }
}