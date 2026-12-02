class Solution {
    public int findMin(int[] nums) {
        int mini = nums[0];
        for(int i=0;i<nums.length;i++){
            mini = Math.min(nums[i], mini);
        }
        return mini;
    }
}
