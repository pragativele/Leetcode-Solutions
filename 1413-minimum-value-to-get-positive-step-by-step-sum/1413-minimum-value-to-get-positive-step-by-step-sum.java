class Solution {
    public int minStartValue(int[] nums) {
        //startval + prefixsum >= 1
        //startval >= 1 - prefixsum(minimum prefixsum)
        //if we find prefixsum of this array and find minimum prefixsum from that array
        int prefixsum = 0;
        int minsum = 0;
        for(int num : nums){
            prefixsum += num;
            if(prefixsum < minsum){
                minsum = prefixsum;
            }
        }
        return 1 - minsum;
    }
}