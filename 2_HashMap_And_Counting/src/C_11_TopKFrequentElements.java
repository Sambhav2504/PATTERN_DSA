import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class C_11_TopKFrequentElements {
    class Solution {
        public int[] topKFrequent(int[] nums, int k) {
            List<Integer>[] bucket = new List[nums.length+1];
            Map<Integer,Integer> frequency = new HashMap<>();
            for(int i:nums){
                frequency.put(i,frequency.getOrDefault(i,0)+1);
            }

            for(int key:frequency.keySet()){
                int freq = frequency.get(key);
                if(bucket[freq]==null){
                    bucket[freq] = new ArrayList<>();
                }
                bucket[freq].add(key);
            }
            int[] res = new int[k];
            int counter = 0;
            for(int pos = bucket.length-1;pos>=0 && counter<k;pos--){
                if(bucket[pos]!=null){
                    for(Integer integer:bucket[pos]){
                        res[counter++]=integer;
                    }
                }
            }
            return res;
        }
    }
}
