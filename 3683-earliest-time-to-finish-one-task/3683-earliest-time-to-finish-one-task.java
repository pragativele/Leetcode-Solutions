class Solution {
    public int earliestTime(int[][] tasks) {
        int val = tasks[0][1] + tasks[0][0];
        for(int i=1; i<tasks.length; i++){
            val = Math.min(val, (tasks[i][0] + tasks[i][1]));
        }
        return val;
    }
}