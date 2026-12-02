class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0; i<index.length; i++){
            int idx = index[i];
            arr.add(idx, nums[i]);
        }
        int ans[] = new int[nums.length];
        for(int i=0; i<arr.size(); i++){
            ans[i] = arr.get(i);
        }
        return ans;
    }
}