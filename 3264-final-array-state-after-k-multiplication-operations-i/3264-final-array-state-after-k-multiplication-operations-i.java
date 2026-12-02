class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        PriorityQueue<int[]> minheap = new PriorityQueue<>((a,b) -> {
            if(a[0] != b[0]){
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        for(int i =0; i<nums.length; i++){
            minheap.offer(new int[]{nums[i], i});
        }
        while(k > 0){
            int top[] = minheap.poll();
            int idx = top[1];
            nums[idx] = top[0] * multiplier;
            minheap.offer(new int[]{nums[idx], idx});
            k--;
        }
        return nums;
    }
}