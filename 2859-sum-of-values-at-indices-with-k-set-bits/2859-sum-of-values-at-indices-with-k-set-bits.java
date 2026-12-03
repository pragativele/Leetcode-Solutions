class Solution {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int ans = 0;
        for(int i=0; i<nums.size(); i++){
            int n = i;
            int count = 0;
            while(n > 0){
                if(n % 2 == 1){
                    count++;
                }
                n = n / 2;
            }
            if(count == k){
                    ans += nums.get(i);
            }
        }
        return ans;
    }
}