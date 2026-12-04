class Solution {
    public int countKDifference(int[] nums, int k) {
        int count = 0;
        int[] freq = new int[101];
        //for i - j = k
        //i - k = j or i + k =j
        //count freq of this j then inc freq of i 
        for(int num : nums){
            if(num - k >= 1){
                count += freq[num-k];
            }
            if(num + k <= 100){
                count += freq[num + k];
            }
            freq[num]++;
        }
        return count;
    }
}