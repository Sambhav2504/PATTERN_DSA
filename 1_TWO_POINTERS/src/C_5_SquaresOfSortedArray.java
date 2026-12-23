public class C_5_SquaresOfSortedArray {
    class Solution {
        public int[] sortedSquares(int[] nums) {
            int n = nums.length;
            int[] ans = new int[n];
            int i = 0,j=nums.length-1,k=n-1;
            while(i<=j){
                if(Math.abs(nums[i])>=Math.abs(nums[j])){
                    ans[k--]=nums[i]*nums[i];
                    i++;
                }else{
                    ans[k--]=nums[j]*nums[j];
                    j--;
                }
            }
            return ans;
        }
    }
}
