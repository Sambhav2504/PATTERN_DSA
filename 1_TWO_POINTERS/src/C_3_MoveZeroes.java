public class C_3_MoveZeroes {
    class Solution {
        public void moveZeroes(int[] nums) {
            int nz = 0,z=0;
            while(nz<nums.length){
                if(nums[nz]!=0){
                    swap(nums,nz,z);
                    nz++;
                    z++;
                }else{
                    nz++;
                }
            }
        }
        public static void swap(int[] arr,int a,int b){
            int temp = arr[a];
            arr[a]=arr[b];
            arr[b] = temp;
        }
    }
}
