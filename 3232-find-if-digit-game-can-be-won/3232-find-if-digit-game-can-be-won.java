class Solution {
    public boolean canAliceWin(int[] nums) {
        int S = 0;
        int D = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] < 10){
                S += nums[i];
            }else{
                D += nums[i];
            }
        }
        return !(D == S);
    }
}