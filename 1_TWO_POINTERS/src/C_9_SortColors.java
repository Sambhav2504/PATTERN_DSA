public class C_9_SortColors {
    class Solution {
        public void sortColors(int[] nums) {
            int n = nums.length;
            int start = 0,middle=0,end=n-1;
            while(middle<=end){
                if(nums[middle]==0){
                    swap(nums,middle,start);
                    middle++;
                    start++;
                }else if(nums[middle]==1){
                    middle++;
                }else{
                    swap(nums,middle,end);
                    end--;
                }
            }
        }
        public void swap(int[] arr,int i,int j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}
