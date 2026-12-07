class Solution {
    public int minOperations(int[] nums) {
        int count = 0;
        if(nums.length == 1){
            return 0;
        }
        for(int i=1; i<nums.length; i++){
            int n = nums[i];
            nums[i] = Math.max(nums[i-1]+1, nums[i]);
            count += nums[i] - n;
        }
        return count;
    }
}