class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int ans = 0;
        int floor = 0;
        for(int i=0; i<requests.length; i++){
            ans += Math.abs(floor - requests[i]);
            floor = requests[i];
        }
        return ans;
    }
}