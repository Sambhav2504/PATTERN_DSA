import java.util.HashSet;
import java.util.Set;

public class C_3_FindMissingAndRepeatingValue {
    class Solution {
        public int[] findMissingAndRepeatedValues(int[][] grid) {
            int n = grid.length;
            int a=0,b=0;
            Set<Integer> set = new HashSet<>();
            for(int i = 0;i<n;i++){
                for(int j = 0;j<grid[i].length;j++){
                    if(set.contains(grid[i][j])){
                        a = grid[i][j];
                        break;
                    }
                    set.add(grid[i][j]);
                }
            }
            int s = n*n;
            int sum = (s*(s+1)/2);
            int gridSum = 0;
            for(int i = 0;i<n;i++){
                for(int j = 0;j<grid[i].length;j++){
                    gridSum+=grid[i][j];
                }
            }
            b = sum+a-gridSum;
            int[] ans = new int[2];
            ans[0] = a;
            ans[1] = b;
            return ans;
        }
    }
}
