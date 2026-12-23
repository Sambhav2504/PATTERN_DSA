public class C_7_ContainerWithMaxWater {
    class Solution {
        public int maxArea(int[] height) {
            int n = height.length;
            int i = 0,j=n-1;
            int ans = 0;
            while(i<j){
                int width = j-i;
                int lh = height[i];
                int rh=height[j];
                int h = Math.min(lh,rh);
                int area = width*h;
                ans = Math.max(ans,area);
                if(lh>rh){
                    j--;
                }else{
                    i++;
                }
            }
            return ans;
        }
    }
}
