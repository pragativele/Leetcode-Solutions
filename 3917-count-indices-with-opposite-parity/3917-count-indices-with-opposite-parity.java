class Solution {
    public int[] countOppositeParity(int[] nums) {
        int evencount = 0;
        int oddcount = 0;
        for(int i=nums.length-1; i>=0; i--){
           if(nums[i] % 2 == 0){
            nums[i] = oddcount;
            evencount++;
           }else{
            nums[i] = evencount;
            oddcount++;
           }
        }
        return nums;
    }
}