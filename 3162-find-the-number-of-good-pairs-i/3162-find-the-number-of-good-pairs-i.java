class Solution {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        int count = 0;
        int maxval = 50;//as per constraints nums[i] <= 50
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : nums1){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        for(int i = 0; i<nums2.length; i++){
            int base = nums2[i] * k;
            for(int val = base; val<=maxval; val+= base){
                if(map.containsKey(val)){
                    count += map.get(val);
                }
            }
        }
        return count;
    }
}