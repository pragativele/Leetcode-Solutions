class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<List<Integer>> ans = new ArrayList<>();
        for(int i : nums){
            int row = map.getOrDefault(i, 0);
            if(row == ans.size()){
                ans.add(new ArrayList<>());
            }
            ans.get(row).add(i);
            map.put(i, row+1);
        }
        return ans;
    }
}