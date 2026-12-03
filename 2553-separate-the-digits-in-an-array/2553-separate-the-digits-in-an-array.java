class Solution {
    public int[] separateDigits(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0; i<nums.length; i++){
            int n = nums[i];
            int idx = arr.size();
            while( n> 0){
                //add ele at there OG order
                arr.add(idx, n % 10);
                n = n / 10;
            }
        }
        int[] ans = new int[arr.size()];
        for(int i=0; i<arr.size(); i++){
            ans[i] = arr.get(i);
        }
        return ans;
    }
}