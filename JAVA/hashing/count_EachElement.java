package JAVA.hashing;
import java.util.*;

public class count_EachElement {
  public static void main(String[] args) {
    int nums[]={1,2,4,2,1,1,3};
    hashmap_approach(nums);
  }
  public static void hashmap_approach(int nums[]){
    Map<Integer,Integer> map= new HashMap<>();
    
    for(int i=0;i<nums.length;i++){
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
    }
    for(Map.Entry<Integer,Integer> entry :map.entrySet()){
        System.out.println(entry.getKey()+"->"+entry.getValue());
    }
  }
}
