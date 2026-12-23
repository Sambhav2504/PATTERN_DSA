import java.util.ArrayList;
import java.util.List;

public class C_9_IntersectionOf2Arrays {
    class Solution {
        public int[] intersect(int[] nums1, int[] nums2) {
            int[] freq = new int[1001];
            for(int num:nums1){
                freq[num]++;
            }
            List<Integer> list = new ArrayList<>();
            for(int num:nums2){
                if(freq[num]>0){
                    list.add(num);
                    freq[num]--;
                }
            }
            int n = list.size();
            int[] ans = new int[n];
            for(int i = 0;i<n;i++){
                ans[i] = list.get(i);
            }
            return ans;
        }
    }
}
