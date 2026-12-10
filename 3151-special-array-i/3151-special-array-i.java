class Solution {
    public boolean isArraySpecial(int[] nums) {
        for(int i=1; i<nums.length; i++){
            boolean one = true;
            boolean two = true;
            if(nums[i] % 2 == 1){
                one = false;
            }
            if(nums[i-1] % 2 == 1){
                two = false;
            }
            if(one == two){
                return false;
            }
        }
        return true;
    }
}