import java.util.HashSet;
import java.util.Set;

public class C_10_LongestConsecutiveSequence {
    class Solution {
        public int longestConsecutive(int[] nums) {
            int n = nums.length;
            if(n==0) return 0;
            int maxLen = 0;
            Set<Integer> set = new HashSet<>();
            for(int i:nums){
                set.add(i);
            }
            for(Integer i:set){
                int ele = i;
                int prevEle = i-1;
                if(!set.contains(prevEle)){
                    int len = 1;
                    int nextEle = ele+1;
                    while(set.contains(nextEle)){
                        len++;
                        nextEle++;
                    }
                    maxLen = Math.max(len,maxLen);
                }

            }
            return maxLen;
        }
    }
}
