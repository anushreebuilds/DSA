package JAVA.hashing;
import java.util.*;

public class highestAndLowest_freq {
    public static void main(String[] args) {
        int nums[]={1,2,4,2,4,1,4,6,2,5,3};
        hashMap_approach(nums);
    }

    public static void hashMap_approach(int nums[]){
        Map<Integer,Integer> map= new HashMap<>();
        int maxfreq=0;
        int maxele=0;
        int minfreq=nums.length; 
        int minele=0;//start looking for minimun frequency from the highest possible frequency(i.e nums.length)

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],(map.getOrDefault(nums[i],0)+1));
        }
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            int count=entry.getKey();
            int element=entry.getValue();

            if(count>maxfreq){
                maxfreq=count;
                maxele=element;
            }

            if(count<minfreq){
                minfreq=count;
                minele=element;
            }
            System.out.println("maximum element = "+ maxele +" maximum frequency = "+maxfreq);
             System.out.println("minimum element = "+ minele +" minimum frequency = "+minfreq);

        }
    }
}
