import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class C_6_GroupAnagrams {
    class Solution {
        public List<List<String>> groupAnagrams(String[] strs) {
            Map<String,List<String>> map = new HashMap<>();
            for(String s:strs){
                int[] freq = new int[26];
                for(char c:s.toCharArray()){
                    freq[c-'a']++;
                }
                StringBuilder keyBuilder = new StringBuilder();
                for(int count:freq){
                    keyBuilder.append("#").append(count);
                }
                String key = keyBuilder.toString();

                if(!map.containsKey(key)){
                    map.put(key,new ArrayList<>());
                }
                map.get(key).add(s);
            }
            return new ArrayList<>(map.values());
        }
    }
}
